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


    public Integer getNbPages() {
        return nbPages;
    }

    public void setNbPages(Integer nbPages) {
        this.nbPages = nbPages;
    }

    @Override
    public int dureeMaxEmprunt() {
        if (this.nbPages > 500) {
            return 28;
        }
        return 21;
    }
}
