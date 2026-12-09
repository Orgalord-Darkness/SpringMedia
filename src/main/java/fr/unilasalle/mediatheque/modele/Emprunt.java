package fr.unilasalle.mediatheque.modele;

import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import fr.unilasalle.mediatheque.modele.Livre;

@Entity
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @NotNull
    private Livre livre;

    private String emprunteur;

    private LocalDate dateEmprunt;

    private LocalDate dateRetourPrevue;

    public Emprunt(Livre livre, String emprunteur, LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        this.livre = livre;
        this.emprunteur = emprunteur;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Emprunt() {}

    public Long getId() {
        return id;
    }

    public Livre getLivre() {
        return livre;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public void setLivre(Livre livre) {
        this.livre = livre;
    }

    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public void setDateRetourPrevue(LocalDate dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }
}
