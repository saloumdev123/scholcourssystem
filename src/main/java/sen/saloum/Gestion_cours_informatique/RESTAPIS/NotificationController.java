package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.NotificationDTO;
import sen.saloum.Gestion_cours_informatique.services.NotificationService;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /** 🔹 Créer une notification */
    @PostMapping("/create/{utilisateurId}")
    public ResponseEntity<NotificationDTO> creerNotification(
            @PathVariable Long utilisateurId,
            @RequestParam String titre,
            @RequestParam String message
    ) {
        return ResponseEntity.ok(notificationService.creerNotification(utilisateurId, titre, message));
    }

    /** 🔹 Récupérer les notifications d’un utilisateur */
    @GetMapping("/user/{utilisateurId}")
    public ResponseEntity<List<NotificationDTO>> getNotifications(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(notificationService.getNotificationsParUtilisateur(utilisateurId));
    }

    /** 🔹 Marquer une notification comme lue */
    @PutMapping("/{notificationId}/read")
    public ResponseEntity<NotificationDTO> marquerCommeLue(@PathVariable Long notificationId) {
        return ResponseEntity.ok(notificationService.marquerCommeLue(notificationId));
    }

    /** 🔹 Supprimer une notification */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        notificationService.supprimerNotification(id);
        return ResponseEntity.noContent().build();
    }
}
