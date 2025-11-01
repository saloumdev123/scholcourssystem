package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sen.saloum.Gestion_cours_informatique.models.Professeur;

import java.util.List;

@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {

    // 🔹 Trouver un professeur par email utilisateur
    @Query("SELECT p FROM Professeur p WHERE p.utilisateur.email = :email")
    Professeur findByEmail(String email);

    // 🔹 Rechercher professeur par matière
    @Query("SELECT p FROM Professeur p WHERE LOWER(p.matiere) LIKE LOWER(CONCAT('%', :matiere, '%'))")
    List<Professeur> findByMatiere(String matiere);

    // 🔹 Lister les professeurs qui enseignent une matière donnée
    @Query("SELECT DISTINCT p FROM Professeur p JOIN p.coursPublies c WHERE LOWER(c.matiere) = LOWER(:matiere)")
    List<Professeur> findProfesseursByCoursMatiere(String matiere);
}
