package sen.saloum.Gestion_cours_informatique.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sen.saloum.Gestion_cours_informatique.models.Parent;

import java.util.List;

@Repository
public interface ParentRepository extends JpaRepository<Parent, Long> {

    // 🔹 Trouver un parent par email utilisateur
    @Query("SELECT p FROM Parent p WHERE p.utilisateur.email = :email")
    Parent findByEmail(String email);

    // 🔹 Lister tous les parents d’un élève donné
    @Query("SELECT p FROM Parent p JOIN p.enfants e WHERE e.id = :eleveId")
    List<Parent> findParentsByEleve(Long eleveId);

    // 🔹 Rechercher parent par téléphone
    @Query("SELECT p FROM Parent p WHERE p.telephone LIKE CONCAT('%', :telephone, '%')")
    List<Parent> searchByTelephone(String telephone);
}
