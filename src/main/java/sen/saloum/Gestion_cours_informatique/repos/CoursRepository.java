package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sen.saloum.Gestion_cours_informatique.models.Cours;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;

import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {

    @Query("SELECT c FROM Cours c WHERE c.niveau = :niveau AND c.visible = true")
    List<Cours> findCoursVisiblesByNiveau(Niveau niveau);

    @Query("SELECT c FROM Cours c WHERE c.auteur.utilisateur.id = :profId")
    List<Cours> findCoursByProfesseur(Long profId);

    @Query("SELECT c FROM Cours c WHERE LOWER(c.titre) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Cours> searchCoursByTitre(String keyword);
}
