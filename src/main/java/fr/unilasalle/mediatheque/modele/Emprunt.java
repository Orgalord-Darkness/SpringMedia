package fr.unilasalle.mediatheque.modele;

import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import fr.unilasalle.mediatheque.modele.Document;

@Entity
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @NotNull
    private Document document;

    private String emprunteur;

    private LocalDate dateEmprunt;

    private LocalDate dateRetourPrevue;

    public Emprunt(Document document, String emprunteur, LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        this.document = document;
        this.emprunteur = emprunteur;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Emprunt() {}

    public Long getId() {
        return id;
    }

    public Document getDocument() {
        return document;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public void setDateRetourPrevue(LocalDate dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }
}
