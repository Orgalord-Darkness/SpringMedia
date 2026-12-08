package fr.unilasalle.mediatheque.web;


import fr.unilasalle.mediatheque.modele.Livre;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

//    Livre livre1 = new Livre("Les Misérables", 1862, "Victor Hugo");
//    Livre livre2 = new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupéry");
//    Livre livre3 = new Livre("L'Etranger", 1942, "Albert Camus");
//    private final List<Livre> livres = List.of(livre1, livre2, livre3);
    private final LivreRepository repo;

    public LivreController(LivreRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Livre> lister() {
//        return livres;
        return repo.findAll();
    }

    @GetMapping("/compte")
    public Long compter() {
//        return livres.size();
        return repo.count();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Livre trouver(@PathVariable Long id) {
        Optional<Livre> livre = repo.findById(id);
        if (livre.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livre introuvable");
        }
        return livre.get();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livre creer(Livre livre) {
        return repo.save(livre);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Livre modifier(@PathVariable Long id, @RequestBody Livre nouveau) {
        Livre livre = trouver(id);
        livre.setTitre(nouveau.getTitre());
        livre.setAnnee(nouveau.getAnnee());
        livre.setAuteur(nouveau.getAuteur());

        return repo.save(livre);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
        }
    }

    @GetMapping("/recherche")
    @ResponseStatus(HttpStatus.OK)
    public List<Livre> rechercher(@RequestParam String titre) {
        return repo.findByTitreContainingIgnoreCase(titre);
    }


}
