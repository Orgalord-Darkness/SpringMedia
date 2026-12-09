package fr.unilasalle.mediatheque.service;

import java.time.*;
import fr.unilasalle.mediatheque.modele.Film;
import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.FilmRepository;
import fr.unilasalle.mediatheque.repository.EmpruntRepository;
import fr.unilasalle.mediatheque.service.AuteurService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.Optional;

@Service
public class FilmService {

    private final FilmRepository repo;
    private final EmpruntRepository empruntRepository;
    private final AuteurService auteurService;

    public FilmService(FilmRepository repo, EmpruntRepository empruntRepository, AuteurService auteurService) {
        this.repo = repo;
        this.empruntRepository = empruntRepository;
        this.auteurService = auteurService;
    }

    public List<Film> lister() {
        return repo.findAll();
    }

    public Film trouver(Long id) {
        Optional<Film> film = repo.findById(id);
        if (film.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable");
        }
        return film.get();
    }

    public Film creer(Film film) {
        film.setAuteur(auteurService.trouver(film.getAuteur().getId()));
        return repo.save(film);
    }
}
