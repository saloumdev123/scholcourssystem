package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sen.saloum.Gestion_cours_informatique.dto.NotificationDTO;
import sen.saloum.Gestion_cours_informatique.mappers.NotificationMapper;
import sen.saloum.Gestion_cours_informatique.models.Notification;
import sen.saloum.Gestion_cours_informatique.models.Utilisateur;
import sen.saloum.Gestion_cours_informatique.repos.NotificationRepository;
import sen.saloum.Gestion_cours_informatique.repos.UtilisateurRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final NotificationMapper notificationMapper;

    public NotificationService(NotificationRepository notificationRepository, UtilisateurRepository utilisateurRepository, NotificationMapper notificationMapper) {
        this.notificationRepository = notificationRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.notificationMapper = notificationMapper;
    }

    /** 🔹 Créer une notification */
    public NotificationDTO creerNotification(Long utilisateurId, String titre, String message) {
        Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Notification notification = Notification.builder()
                .titre(titre)
                .message(message)
                .dateCreation(LocalDateTime.now())
                .utilisateur(utilisateur)
                .lu(false)
                .build();

        return notificationMapper.toDto(notificationRepository.save(notification));
    }

    /** 🔹 Récupérer toutes les notifications d’un utilisateur */
    public List<NotificationDTO> getNotificationsParUtilisateur(Long utilisateurId) {
        return notificationRepository.findByUtilisateurIdOrderByDateCreationDesc(utilisateurId)
                .stream()
                .map(notificationMapper::toDto)
                .collect(Collectors.toList());
    }

    /** 🔹 Marquer une notification comme lue */
    public NotificationDTO marquerCommeLue(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        notification.setLu(true);
        return notificationMapper.toDto(notificationRepository.save(notification));
    }

    /** 🔹 Supprimer une notification */
    public void supprimerNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
