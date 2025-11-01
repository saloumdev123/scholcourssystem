package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sen.saloum.Gestion_cours_informatique.models.Eleve;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;

import java.util.List;

public interface EleveRepository extends JpaRepository<Eleve, Long> {

    @Query("SELECT e FROM Eleve e WHERE e.classe.id = :classeId")
    List<Eleve> findByClasse(Long classeId);

    @Query("SELECT e FROM Eleve e WHERE e.niveau = :niveau")
    List<Eleve> findByNiveau(Niveau niveau);
}
