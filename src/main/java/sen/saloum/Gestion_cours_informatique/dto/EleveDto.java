package sen.saloum.Gestion_cours_informatique.dto;

import lombok.*;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;
import sen.saloum.Gestion_cours_informatique.models.Classe;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EleveDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private Niveau niveau;
    private Long classeId;
    private String matricule;
    private Classe classe;


    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

    public Long getClasseId() {
        return classeId;
    }

    public void setClasseId(Long classeId) {
        this.classeId = classeId;
    }
}
