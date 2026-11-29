
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.domain.Employe;
import fr.ece.autoloc.domain.RoleEmploye;
import fr.ece.autoloc.repository.AgenceRepository;
import fr.ece.autoloc.service.EmployeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/employes")
public class EmployeWebController {

    private final EmployeService employeService;
    private final AgenceRepository agenceRepository;

    public EmployeWebController(
            EmployeService employeService,
            AgenceRepository agenceRepository) {
        this.employeService = employeService;
        this.agenceRepository = agenceRepository;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("employes", employeService.getAllEmployes());
        return "employes";
    }

    @GetMapping("/ajouter")
    public String ajouter(Model model) {
        model.addAttribute("employe", new Employe());
        ajouterDonneesFormulaire(model);
        return "employe-form";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("employe", employeService.getEmployeById(id));
        ajouterDonneesFormulaire(model);
        return "employe-form";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(
            @ModelAttribute Employe employe,
            @RequestParam Long agenceId) {

        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Agence introuvable : " + agenceId));

        employe.setAgence(agence);
        employeService.saveEmploye(employe);

        return "redirect:/admin/employes";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        employeService.deleteEmploye(id);
        return "redirect:/admin/employes";
    }

    private void ajouterDonneesFormulaire(Model model) {
        model.addAttribute("agences", agenceRepository.findAll());
        model.addAttribute("roles", RoleEmploye.values());
    }
}
