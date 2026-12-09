package fr.unilasalle.mediatheque.modele;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @NotBlank
//    private String dtype;

    @ManyToOne
    @NotNull
    private Auteur auteur;

    @NotBlank
    private String titre;
    private Integer annee;
    private boolean disponible;

    public Document(Auteur auteur, String titre, Integer annee, boolean disponible) {
        this.auteur = auteur;
        this.titre = titre;
        this.annee = annee;
        this.disponible = disponible;
    }

    public Document() {}

    public Long getId() {
        return id;
    }

    public Auteur getAuteur() {
        return auteur;
    }

    public String getTitre() {
        return titre;
    }

    public Integer getAnnee() {
        return annee;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setAuteur(Auteur auteur) {
        this.auteur = auteur;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public abstract int dureeMaxEmprunt();
}
