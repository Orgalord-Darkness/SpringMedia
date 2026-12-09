package fr.unilasalle.mediatheque.modele;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;

@Entity
public class Livre extends Document{

    private Integer nbPages;

    public Livre(Integer nbPages) {
        this.nbPages = nbPages;
    }

    public Livre() {}

    @Override
    public int dureeMaxEmprunt() {
        return 21;
    }

    public Integer getNbPages() {
        return nbPages;
    }

    public void setNbPages(Integer nbPages) {
        this.nbPages = nbPages;
    }
}
