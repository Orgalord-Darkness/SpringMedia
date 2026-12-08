package fr.unilasalle.mediatheque.repository;

import fr.unilasalle.mediatheque.modele.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre, Long> {

}
