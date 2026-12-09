package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Livre;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import fr.unilasalle.mediatheque.modele.Document;
import org.springframework.web.bind.annotation.*;
import fr.unilasalle.mediatheque.service.DocumentService;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService documentService) {
        this.service = documentService;
    }

    @GetMapping
    public List<Document> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Document trouver(@PathVariable Long id) {
        return service.trouver(id);

    }

    @PostMapping("/{id}/emprunter")
    @ResponseStatus(HttpStatus.OK)
    public Document emprunter(@PathVariable Long id, @RequestParam String emprunteur) {
        return service.emprunter(id, emprunteur);
    }

    @PostMapping("/{id}/rendre")
    @ResponseStatus(HttpStatus.OK)
    public Document rendre(@PathVariable Long id) {
        return service.rendre(id);
    }
}
