package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.domain.CategorieVehicule;
import fr.ece.autoloc.domain.StatutVehicule;
import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.repository.AgenceRepository;
import fr.ece.autoloc.service.VehiculeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/vehicules")
public class VehiculeWebController {

    private final VehiculeService vehiculeService;
    private final AgenceRepository agenceRepository;

    public VehiculeWebController(
            VehiculeService vehiculeService,
            AgenceRepository agenceRepository) {
        this.vehiculeService = vehiculeService;
        this.agenceRepository = agenceRepository;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("vehicules", vehiculeService.getAllVehicules());
        return "vehicules";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("vehicule", new Vehicule());
        ajouterDonneesFormulaire(model);
        return "vehicule-form";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        Vehicule vehicule = vehiculeService.getVehiculeById(id);

        model.addAttribute("vehicule", vehicule);
        ajouterDonneesFormulaire(model);
        return "vehicule-form";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(
            @ModelAttribute Vehicule vehicule,
            @RequestParam Long agenceId) {

        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Agence introuvable : " + agenceId));

        vehicule.setAgence(agence);
        vehiculeService.saveVehicule(vehicule);

        return "redirect:/admin/vehicules";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
        return "redirect:/admin/vehicules";
    }

    private void ajouterDonneesFormulaire(Model model) {
        model.addAttribute("agences", agenceRepository.findAll());
        model.addAttribute("categories", CategorieVehicule.values());
        model.addAttribute("statuts", StatutVehicule.values());
    }
}