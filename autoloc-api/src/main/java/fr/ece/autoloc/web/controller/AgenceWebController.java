package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.service.AgenceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/agences")
public class AgenceWebController {

    private final AgenceService agenceService;

    public AgenceWebController(AgenceService agenceService) {
        this.agenceService = agenceService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("agences", agenceService.getAllAgences());
        return "agences";
    }

    @GetMapping("/ajouter")
    public String ajouter(
            @RequestParam(required = false) String retour,
            Model model) {

        model.addAttribute("agence", new Agence());
        model.addAttribute("retour", retour);

        return "agence-form";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("agence", agenceService.getAgenceById(id));
        model.addAttribute("retour", null);

        return "agence-form";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(
            @ModelAttribute Agence agence,
            @RequestParam(required = false) String retour) {

        agenceService.saveAgence(agence);

        if ("/admin/vehicules/nouveau".equals(retour)) {
            return "redirect:/admin/vehicules/nouveau";
        }

        return "redirect:/agences";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        agenceService.deleteAgence(id);
        return "redirect:/agences";
    }
}