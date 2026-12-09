package fr.unilasalle.mediatheque.service;

import java.util.List;
import java.util.Optional;

import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import fr.unilasalle.mediatheque.repository.AuteurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuteurService {

    final private AuteurRepository repo;
    final private LivreRepository livreRepository;

    public AuteurService(AuteurRepository repo,  LivreRepository livreRepository) {
        this.repo = repo;
        this.livreRepository = livreRepository;
    }

    public List<Auteur> lister() {
        return repo.findAll();
    }

    public Auteur trouver(Long id) {
        Optional<Auteur> auteur = repo.findById(id);
        if (auteur.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Auteur introuvable");
        }
        return auteur.get();
    }

//    public Livre listerLivres(Long id) {
//        Auteur auteur = trouver(id);
//        return livreService.listerParAuteur(auteur);
//    }
//}
    public List<Livre> livresDe(Long id) {
        trouver(id); // 404 si l'auteur n'existe pas
        return livreRepository.findByAuteurId(id);
    }

    public Auteur creer (Auteur requete) {
        return repo.save(requete);
    }

    public Auteur modifier(Long id, Auteur requete) {
        if(id == null) {
            return null;
        }
        Optional <Auteur> trouver = repo.findById(id);
        if (trouver.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Auteur introuvable");
        }
        Auteur auteur = trouver.get();
        if(!(requete.getNom().isEmpty()) && !requete.getNom().equals(auteur.getNom())) {
            auteur.setNom(requete.getNom());
        }
        if(!(requete.getPrenom().isEmpty()) && !requete.getPrenom().equals(auteur.getPrenom())) {
            auteur.setPrenom(requete.getPrenom());
        }
        return repo.save(auteur);
    }

    public void supprimer(Long id) {
        boolean error = false;
        if (id == null) {
            error = true;
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Identifiant incorrect");
        }
        if (!repo.existsById(id)) {
            error = true;
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Auteur introuvable");
        }
//        Livre livre = repo.getLivreByIdAuteur(id);
//        if (livre != null) {
//            error = true;
//            throw new  ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "Cet Auteur a un livre enregistré en mediatheque");
//        }
        if (!error)  {
            repo.deleteById(id);
        }
    }
}
