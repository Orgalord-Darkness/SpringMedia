package fr.unilasalle.mediatheque.modele;

public class Livre {

    private String titre;
    private Integer annee;
    private String auteur;

    public Livre(String titre, Integer annee, String auteur) {
        this.titre = titre;
        this.annee = annee;
        this.auteur = auteur;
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

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAnnee(Integer annee) {
        this.annee = annee;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

}
