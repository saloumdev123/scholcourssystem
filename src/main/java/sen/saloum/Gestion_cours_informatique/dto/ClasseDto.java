package sen.saloum.Gestion_cours_informatique.dto;

import lombok.*;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClasseDto {
    private Long id;
    private String nom;
    private Niveau niveau;
    private Long professeurPrincipalId;
    private List<Long> elevesIds;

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

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

    public Long getProfesseurPrincipalId() {
        return professeurPrincipalId;
    }

    public void setProfesseurPrincipalId(Long professeurPrincipalId) {
        this.professeurPrincipalId = professeurPrincipalId;
    }

    public List<Long> getElevesIds() {
        return elevesIds;
    }

    public void setElevesIds(List<Long> elevesIds) {
        this.elevesIds = elevesIds;
    }
}
