package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sen.saloum.Gestion_cours_informatique.models.Devoir;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DevoirRepository extends JpaRepository<Devoir, Long> {

    // 🔹 Trouver tous les devoirs d’un cours
    @Query("SELECT d FROM Devoir d WHERE d.cours.id = :coursId")
    List<Devoir> findByCours(Long coursId);

    // 🔹 Trouver les devoirs dont la date limite est dépassée
    @Query("SELECT d FROM Devoir d WHERE d.dateLimite < :today")
    List<Devoir> findDevoirsEnRetard(LocalDate today);

    // 🔹 Rechercher par mot clé (titre du devoir)
    @Query("SELECT d FROM Devoir d WHERE LOWER(d.titre) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Devoir> searchByTitre(String keyword);
}
