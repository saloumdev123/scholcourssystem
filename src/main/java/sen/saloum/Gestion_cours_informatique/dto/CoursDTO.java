package sen.saloum.Gestion_cours_informatique.dto;

import lombok.Data;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;
import java.time.LocalDateTime;

@Data
public class CoursDTO {
    private Long id;
    private String titre;
    private String description;
    private Niveau niveau;
    private String matiere;
    private String type;
    private String fichierUrl;
    private LocalDateTime dateCreation;
    private String auteurNomComplet;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFichierUrl() {
        return fichierUrl;
    }

    public void setFichierUrl(String fichierUrl) {
        this.fichierUrl = fichierUrl;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getAuteurNomComplet() {
        return auteurNomComplet;
    }

    public void setAuteurNomComplet(String auteurNomComplet) {
        this.auteurNomComplet = auteurNomComplet;
    }
}
