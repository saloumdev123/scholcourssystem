package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sen.saloum.Gestion_cours_informatique.models.Progression;

import java.util.Optional;

public interface ProgressionRepository extends JpaRepository<Progression, Long> {

    @Query("SELECT p FROM Progression p WHERE p.eleve.id = :eleveId AND p.cours.id = :coursId")
    Optional<Progression> findByEleveAndCours(Long eleveId, Long coursId);

    @Query("SELECT AVG(p.pourcentage) FROM Progression p WHERE p.eleve.id = :eleveId")
    Double moyenneProgression(Long eleveId);
}
