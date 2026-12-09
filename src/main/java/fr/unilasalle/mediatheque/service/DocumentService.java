package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Document;
import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.modele.Document;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.EmpruntRepository;
import fr.unilasalle.mediatheque.repository.DocumentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {

    private final DocumentRepository repo;
    private final EmpruntRepository empruntRepository;
    private final AuteurService auteurService;
    public DocumentService(DocumentRepository repo,  AuteurService auteurService,  EmpruntRepository empruntRepository) {
        this.repo = repo;
        this.empruntRepository =  empruntRepository;
        this.auteurService = auteurService;
    }

    public List<Document> lister() {
        return repo.findAll();
    }

    public Long compter() {
        return repo.count();
    }

    public Document trouver(Long id) {
        Optional<Document> document = repo.findById(id);
        if (document.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Document introuvable");
        }
        return document.get();
    }

    @Transactional
    public Document emprunter(Long id, String emprunteur) {
        Document document = trouver(id);
        if (!document.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce document est déjà emprunté");
        } else {
            document.setDisponible(false);
            Emprunt emprunt = new Emprunt(document, emprunteur, LocalDate.now(), LocalDate.now().plusDays(document.dureeMaxEmprunt()));
            empruntRepository.save(emprunt);
            repo.save(document);
            return document;
        }
    }

    public Document rendre(Long id) {
        Document document = trouver(id);
        if (document.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce document a déjà été rendu");
        } else {
            document.setDisponible(true);
            repo.save(document);
            return document;
        }
    }
}
