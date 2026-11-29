
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Contrat;
import fr.ece.autoloc.service.ContratService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
public class ContratController {

    private final ContratService contratService;

    public ContratController(ContratService contratService) {
        this.contratService = contratService;
    }

    @GetMapping
    public List<Contrat> getAll() {
        return contratService.getAllContrats();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contrat> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(contratService.getContratById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Contrat create(@RequestBody Contrat contrat) {
        return contratService.saveContrat(contrat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contrat> update(
            @PathVariable Long id,
            @RequestBody Contrat contrat) {
        try {
            contratService.getContratById(id);
            contrat.setIdContrat(id);
            return ResponseEntity.ok(contratService.saveContrat(contrat));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            contratService.deleteContrat(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
