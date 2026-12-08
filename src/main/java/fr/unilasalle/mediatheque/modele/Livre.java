package fr.unilasalle.mediatheque.modele;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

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

    @Column(name="auteur", nullable = false)
    private String auteur;

    @Column(name="disponible", nullable=false)
    private boolean disponible;

    public Livre() {}

    public Livre(String titre, Integer annee, String auteur, Boolean disponible) {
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

    public String getAuteur() {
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

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

}
