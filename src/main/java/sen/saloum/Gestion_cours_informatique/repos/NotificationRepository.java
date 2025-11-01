package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sen.saloum.Gestion_cours_informatique.models.Notification;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    @Query("SELECT n FROM Notification n WHERE n.utilisateur.id = :userId ORDER BY n.dateCreation DESC")
    List<Notification> findAllByUtilisateur(Long userId);

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.utilisateur.id = :userId AND n.lu = false")
    long countUnreadNotifications(Long userId);
    // 🔹 Trouver toutes les notifications d’un utilisateur, triées par date de création (plus récentes d’abord)
    List<Notification> findByUtilisateurIdOrderByDateCreationDesc(Long utilisateurId);
}
