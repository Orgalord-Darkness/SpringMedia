package fr.unilasalle.mediatheque.web;


import fr.unilasalle.mediatheque.modele.Livre;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    Livre livre1 = new Livre("Les Misérables", 1862, "Victor Hugo");
    Livre livre2 = new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupéry");
    Livre livre3 = new Livre("L'Etranger", 1942, "Albert Camus");
    private final List<Livre> livres = List.of(livre1, livre2, livre3);

    @GetMapping
    public List<Livre> lister() {
        return livres;
    }

}
