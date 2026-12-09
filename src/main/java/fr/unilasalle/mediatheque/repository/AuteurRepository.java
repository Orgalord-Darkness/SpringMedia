package fr.unilasalle.mediatheque.repository;

import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuteurRepository extends JpaRepository<Auteur, Long>{
//    public Livre getLivreByIdAuteur(Long idAuteur);
}
