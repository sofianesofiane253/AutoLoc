
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.service.VehiculeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/vehicules")
public class VehiculeCatalogueController {

    private final VehiculeService vehiculeService;

    public VehiculeCatalogueController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    public String catalogue(
            @RequestParam(required = false) String q,
            Model model) {

        model.addAttribute("vehicules", vehiculeService.rechercher(q));
        model.addAttribute("q", q == null ? "" : q);

        return "catalogue-vehicules";
    }
}
