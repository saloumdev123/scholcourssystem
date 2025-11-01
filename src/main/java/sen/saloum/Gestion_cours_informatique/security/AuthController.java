package sen.saloum.Gestion_cours_informatique.security;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.UtilisateurDto;
import sen.saloum.Gestion_cours_informatique.enums.Role;
import sen.saloum.Gestion_cours_informatique.exceptions.InvalidTokenException;
import sen.saloum.Gestion_cours_informatique.models.Utilisateur;
import sen.saloum.Gestion_cours_informatique.repos.UtilisateurRepository;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "Endpoints pour l'authentification et la gestion des comptes utilisateurs")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthService authService, UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ LOGIN UTILISATEUR
    @Operation(summary = "Connexion d’un utilisateur")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(response);
    }

    // ✅ INSCRIPTION / ENREGISTREMENT
    @Operation(summary = "Créer un nouvel utilisateur")
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody RegisterRequest request) {
        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Un utilisateur avec cet email existe déjà."));
        }

        Utilisateur user = new Utilisateur();
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setEmail(request.getEmail());
        user.setTelephone(request.getTelephone());
        user.setAdresse(request.getAdresse());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : Role.ELEVE);

        utilisateurRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Utilisateur créé avec succès !");
        response.put("utilisateur", user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ✅ RAFRAÎCHIR TOKEN
    @Operation(summary = "Rafraîchir le token JWT")
    @PostMapping("/refresh-token")
    public ResponseEntity<AuthResponse> refreshToken(@RequestBody TokenRefreshRequest request) {
        AuthResponse response = authService.refreshToken(request.getRefreshToken());
        return ResponseEntity.ok(response);
    }

    // ✅ DÉCONNEXION
    @Operation(summary = "Déconnexion (invalider le token)")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody TokenRefreshRequest request) {
        authService.logout(request.getRefreshToken());
        return ResponseEntity.noContent().build();
    }

    // ✅ MOT DE PASSE OUBLIÉ
    @Operation(summary = "Envoyer un lien de réinitialisation de mot de passe")
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        log.info("Demande de réinitialisation pour email : {}", request.getEmail());
        try {
            authService.forgotPassword(request.getEmail());
            return ResponseEntity.ok(Map.of("message", "Lien de réinitialisation envoyé à votre adresse email."));
        } catch (sen.saloum.Gestion_cours_informatique.exceptions.UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Utilisateur non trouvé"));
        } catch (Exception e) {
            log.error("Erreur inattendue pour forgot-password : {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Erreur interne"));
        }
    }

    // ✅ RÉINITIALISER MOT DE PASSE
    @Operation(summary = "Réinitialiser le mot de passe via le lien envoyé par mail")
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        try {
            authService.resetPassword(request.get("token"), request.get("newPassword"));
            return ResponseEntity.ok(Map.of("message", "Mot de passe réinitialisé avec succès."));
        } catch (InvalidTokenException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Token invalide ou expiré."));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Erreur serveur."));
        }
    }

    // ✅ PROFIL UTILISATEUR CONNECTÉ
    @Operation(summary = "Obtenir le profil de l’utilisateur connecté")
    @GetMapping("/profile")
    public ResponseEntity<UtilisateurDto> getProfile(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String email = authentication.getName();
        Utilisateur user = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));

        UtilisateurDto dto = new UtilisateurDto();
        dto.setId(user.getId());
        dto.setNom(user.getNom());
        dto.setPrenom(user.getPrenom());
        dto.setEmail(user.getEmail());
        dto.setTelephone(user.getTelephone());
        dto.setAdresse(user.getAdresse());
        dto.setRole(user.getRole());

        return ResponseEntity.ok(dto);
    }

    // ✅ MISE À JOUR DU PROFIL
    @Operation(summary = "Mettre à jour le profil de l’utilisateur connecté")
    @PutMapping("/profile")
    public ResponseEntity<UtilisateurDto> updateProfile(
            Authentication authentication,
            @RequestBody UtilisateurDto dto
    ) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String email = authentication.getName();
        Utilisateur user = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));

        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setTelephone(dto.getTelephone());
        user.setAdresse(dto.getAdresse());

        utilisateurRepository.save(user);

        // ✅ Nouveau nom pour éviter le conflit
        UtilisateurDto updatedDto = new UtilisateurDto();
        updatedDto.setId(user.getId());
        updatedDto.setNom(user.getNom());
        updatedDto.setPrenom(user.getPrenom());
        updatedDto.setEmail(user.getEmail());
        updatedDto.setTelephone(user.getTelephone());
        updatedDto.setAdresse(user.getAdresse());
        updatedDto.setRole(user.getRole());

        return ResponseEntity.ok(updatedDto);
    }

}
