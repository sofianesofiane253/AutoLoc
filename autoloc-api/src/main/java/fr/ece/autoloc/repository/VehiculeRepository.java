
package fr.ece.autoloc.repository;

import fr.ece.autoloc.domain.StatutVehicule;
import fr.ece.autoloc.domain.Vehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    boolean existsByImmatriculation(String immatriculation);

    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByMarqueContainingIgnoreCaseOrModeleContainingIgnoreCase(
            String marque,
            String modele
    );

    // Charger les véhicules avec leurs agences
    @Query("SELECT v FROM Vehicule v LEFT JOIN FETCH v.agence")
    List<Vehicule> findAllWithAgence();
}
