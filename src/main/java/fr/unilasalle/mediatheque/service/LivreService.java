package fr.unilasalle.mediatheque.service;

import java.time.*;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import fr.unilasalle.mediatheque.repository.EmpruntRepository;
import fr.unilasalle.mediatheque.service.AuteurService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    private final LivreRepository repo;
    private final EmpruntRepository empruntRepository;
    private final AuteurService auteurService;
    public LivreService(LivreRepository repo,  AuteurService auteurService,  EmpruntRepository empruntRepository) {
        this.repo = repo;
        this.empruntRepository =  empruntRepository;
        this.auteurService = auteurService;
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
        livre.setAuteur(auteurService.trouver(livre.getAuteur().getId()));
        return repo.save(livre);
    }

    public Livre modifier(Long id, Livre nouveau) {
        Livre livre = trouver(id);
        livre.setTitre(nouveau.getTitre());
        livre.setAnnee(nouveau.getAnnee());
        livre.setAuteur(auteurService.trouver(nouveau.getAuteur().getId()));
        livre.setNbPages(nouveau.getNbPages());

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

//    public Livre listerParAuteur(Auteur auteur) {
//        return repo.findByAuteur(auteur);
//    }

}
