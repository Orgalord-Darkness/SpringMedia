package fr.unilasalle.mediatheque.modele;

import fr.unilasalle.mediatheque.modele.Auteur;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="titre", length = 100, nullable = false)
    @NotBlank
    private String titre;

    @Column(name="annee",  nullable = false)
    private Integer annee;

    @ManyToOne
    @NotNull
    private Auteur auteur;

    @Column(name="disponible", nullable=false)
    private boolean disponible;

    public Livre() {}

    public Livre(String titre, Integer annee, Auteur auteur, Boolean disponible) {
        this.titre = titre;
        this.annee = annee;
        this.auteur = auteur;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public Integer getAnnee() {
        return annee;
    }

    public Auteur getAuteur() {
        return auteur;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public void setAuteur(Auteur auteur) {
        this.auteur = auteur;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

}
