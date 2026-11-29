
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.service.VehiculeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;

    public VehiculeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.getAllVehicules();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(vehiculeService.getVehiculeById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.saveVehicule(vehicule));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(
            @PathVariable Long id,
            @RequestBody Vehicule vehicule) {
        try {
            vehiculeService.getVehiculeById(id);
            vehicule.setIdVehicule(id);
            return ResponseEntity.ok(vehiculeService.saveVehicule(vehicule));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            vehiculeService.deleteVehicule(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
