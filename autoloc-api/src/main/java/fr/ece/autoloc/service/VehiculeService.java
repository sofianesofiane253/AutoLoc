
package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.domain.StatutVehicule;
import fr.ece.autoloc.repository.VehiculeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculeService {

    private final VehiculeRepository vehiculeRepository;

    public VehiculeService(VehiculeRepository vehiculeRepository) {
        this.vehiculeRepository = vehiculeRepository;
    }

    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAllWithAgence();
    }

    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Véhicule introuvable : " + id
                        ));
    }

    public Vehicule saveVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Véhicule introuvable : " + id
            );
        }
        vehiculeRepository.deleteById(id);
    }

    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(
                StatutVehicule.DISPONIBLE
        );
    }

    public List<Vehicule> rechercher(String motCle) {
        if (motCle == null || motCle.isBlank()) {
            return getVehiculesDisponibles();
        }

        return vehiculeRepository
                .findByMarqueContainingIgnoreCaseOrModeleContainingIgnoreCase(
                        motCle.trim(),
                        motCle.trim()
                );
    }
}
