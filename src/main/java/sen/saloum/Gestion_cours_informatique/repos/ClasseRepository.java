package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sen.saloum.Gestion_cours_informatique.models.Classe;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;

import java.util.List;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {

    // 🔹 Trouver les classes par niveau (6e, 5e, Terminale, etc.)
    @Query("SELECT c FROM Classe c WHERE c.niveau = :niveau")
    List<Classe> findByNiveau(Niveau niveau);

    // 🔹 Trouver les classes d’un professeur principal
    @Query("SELECT c FROM Classe c WHERE c.professeurPrincipal.id = :professeurId")
    List<Classe> findByProfesseurPrincipal(Long professeurId);

    // 🔹 Rechercher une classe par nom
    @Query("SELECT c FROM Classe c WHERE LOWER(c.nom) LIKE LOWER(CONCAT('%', :nom, '%'))")
    List<Classe> searchByNom(String nom);
}
