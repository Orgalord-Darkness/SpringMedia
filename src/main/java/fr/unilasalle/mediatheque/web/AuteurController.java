package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.service.AuteurService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auteurs")
public class AuteurController {

    private final AuteurService service;

    public  AuteurController(AuteurService service) {
        this.service = service;
    }

    @GetMapping
    public List<Auteur> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    public Auteur trouver(@PathVariable Long id) {
        return service.trouver(id);
    }

    @GetMapping("/{id}/livres")
    public List<Livre> listerLivres(@PathVariable Long id) {
//        return service.listerLivres(id);
        return service.livresDe(id);
    }

    @PostMapping
    public Auteur creer(@Valid @RequestBody Auteur auteur) {
        return service.creer(auteur);
    }

}
