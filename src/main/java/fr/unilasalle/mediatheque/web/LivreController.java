package fr.unilasalle.mediatheque.web;


import fr.unilasalle.mediatheque.modele.Livre;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import fr.unilasalle.mediatheque.service.LivreService;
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

    private final LivreService service;

    public LivreController(LivreService service) {
        this.service = service;
    }

    @GetMapping
    public List<Livre> lister() {
//        return livres;
        return service.lister();
    }

    @GetMapping("/compte")
    public Long compter() {
//        return livres.size();
        return service.compter();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Livre trouver(@PathVariable Long id) {
        return service.trouver(id);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livre creer(@Valid @RequestBody Livre livre) {
        return service.creer(livre);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Livre modifier(@PathVariable Long id, @RequestBody Livre nouveau) {
        return service.modifier(id, nouveau);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }

    @GetMapping("/recherche")
    @ResponseStatus(HttpStatus.OK)
    public List<Livre> rechercher(@RequestParam String titre) {
        return service.rechercher(titre);
    }

    @PostMapping("/{id}/emprunter")
    @ResponseStatus(HttpStatus.OK)
    public Livre emprunter(@PathVariable Long id) {
        return service.emprunter(id);
    }

    @PostMapping("/{id}/rendre")
    @ResponseStatus(HttpStatus.OK)
    public Livre rendre(@PathVariable Long id) {
        return service.rendre(id);
    }



}
