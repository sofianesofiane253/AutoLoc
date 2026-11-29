
package fr.ece.autoloc.repository;

import fr.ece.autoloc.domain.Reservation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    @EntityGraph(attributePaths = {"vehicule"})
    List<Reservation> findByClient_IdClientOrderByDateDebutDesc(
            Long idClient
    );

    List<Reservation> findByVehicule_IdVehicule(Long idVehicule);
}
