
package fr.ece.autoloc.repository;

import fr.ece.autoloc.domain.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    List<Paiement> findByContrat_IdContrat(Long idContrat);
}
