
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Paiement;
import fr.ece.autoloc.service.PaiementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @GetMapping
    public List<Paiement> getAll() {
        return paiementService.getAllPaiements();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(paiementService.getPaiementById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/contrat/{idContrat}")
    public List<Paiement> getByContrat(@PathVariable Long idContrat) {
        return paiementService.getPaiementsByContrat(idContrat);
    }

    @PostMapping
    public Paiement create(@RequestBody Paiement paiement) {
        return paiementService.savePaiement(paiement);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paiement> update(
            @PathVariable Long id,
            @RequestBody Paiement paiement) {
        try {
            paiementService.getPaiementById(id);
            paiement.setIdPaiement(id);
            return ResponseEntity.ok(paiementService.savePaiement(paiement));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            paiementService.deletePaiement(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
