package fr.unilasalle.mediatheque.modele;

import jakarta.persistence.Entity;

@Entity
public class Film extends Document {

    public Film () {}

    private Integer dureeMinutes;

    public Film (Integer dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    public Integer getDureeMinutes() {
        return dureeMinutes;
    }

    public void setDureeMinutes(Integer dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    @Override
    public int dureeMaxEmprunt() {
        return 7;
    }
}
