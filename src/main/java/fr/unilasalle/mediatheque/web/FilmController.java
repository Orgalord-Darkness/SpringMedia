package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Film;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import fr.unilasalle.mediatheque.service.FilmService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/films")
public class FilmController {
    private final FilmService service;

    public  FilmController(FilmService service) {
        this.service = service;
    }
    @GetMapping
    public List<Film> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Film trouver(@PathVariable Long id) {
        return service.trouver(id);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Film creer(@Valid @RequestBody Film film) {
        return service.creer(film);
    }

}
