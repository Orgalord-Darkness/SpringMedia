package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    private final LivreRepository repo;

    public LivreService(LivreRepository repo) {
        this.repo = repo;
    }

    public List<Livre> lister() {
        return repo.findAll();
    }

    public Long compter() {
        return repo.count();
    }

    public Livre trouver(Long id) {
        Optional<Livre> livre = repo.findById(id);
        if (livre.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livre introuvable");
        }
        return livre.get();
    }

    public Livre creer(Livre livre) {
        return repo.save(livre);
    }

    public Livre modifier(Long id, Livre nouveau) {
        Livre livre = trouver(id);
        livre.setTitre(nouveau.getTitre());
        livre.setAnnee(nouveau.getAnnee());
        livre.setAuteur(nouveau.getAuteur());

        return repo.save(livre);
    }

    public void supprimer(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
        }
    }

    public List<Livre> rechercher(String titre) {
        return repo.findByTitreContainingIgnoreCase(titre);
    }

    public Livre emprunter(Long id) {
        Livre livre = trouver(id);
        if (!livre.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce livre est déjà emprunté");
        } else {
            livre.setDisponible(false);
            repo.save(livre);
            return livre;
        }
    }

    public Livre rendre(Long id) {
        Livre livre = trouver(id);
        if (livre.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce livre a déjà été rendu");
        } else {
            livre.setDisponible(true);
            repo.save(livre);
            return livre;
        }
    }

}
