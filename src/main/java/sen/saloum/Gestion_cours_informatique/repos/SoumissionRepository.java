package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sen.saloum.Gestion_cours_informatique.models.Soumission;

import java.util.List;

public interface SoumissionRepository extends JpaRepository<Soumission, Long> {

    @Query("SELECT s FROM Soumission s WHERE s.devoir.id = :devoirId")
    List<Soumission> findByDevoir(Long devoirId);

    @Query("SELECT s FROM Soumission s WHERE s.eleve.id = :eleveId")
    List<Soumission> findByEleve(Long eleveId);
}
