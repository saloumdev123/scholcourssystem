package sen.saloum.Gestion_cours_informatique.models;

import jakarta.persistence.*;
import lombok.*;
import sen.saloum.Gestion_cours_informatique.enums.Niveau;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Classe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Enumerated(EnumType.STRING)
    private Niveau niveau;

    @ManyToOne
    private Professeur professeurPrincipal;

    @OneToMany(mappedBy = "classe")
    private List<Eleve> eleves;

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

    public Professeur getProfesseurPrincipal() {
        return professeurPrincipal;
    }

    public void setProfesseurPrincipal(Professeur professeurPrincipal) {
        this.professeurPrincipal = professeurPrincipal;
    }

    public List<Eleve> getEleves() {
        return eleves;
    }

    public void setEleves(List<Eleve> eleves) {
        this.eleves = eleves;
    }
}
