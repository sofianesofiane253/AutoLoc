
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Client;
import fr.ece.autoloc.domain.CompteUtilisateur;
import fr.ece.autoloc.repository.CompteUtilisateurRepository;
import fr.ece.autoloc.service.ReservationService;
import fr.ece.autoloc.service.VehiculeService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
public class ReservationWebController {

    private final ReservationService reservationService;
    private final VehiculeService vehiculeService;
    private final CompteUtilisateurRepository compteRepository;

    public ReservationWebController(
            ReservationService reservationService,
            VehiculeService vehiculeService,
            CompteUtilisateurRepository compteRepository) {
        this.reservationService = reservationService;
        this.vehiculeService = vehiculeService;
        this.compteRepository = compteRepository;
    }

    private Client clientConnecte(Authentication authentication) {
        CompteUtilisateur compte = compteRepository
                .findByEmailIgnoreCase(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Compte utilisateur introuvable."));

        if (compte.getClient() == null) {
            throw new IllegalArgumentException(
                    "Aucun profil client n'est associé à ce compte.");
        }

        return compte.getClient();
    }

    @GetMapping("/reservation/nouvelle/{idVehicule}")
    public String formulaire(
            @PathVariable Long idVehicule,
            Model model) {

        model.addAttribute(
                "vehicule",
                vehiculeService.getVehiculeById(idVehicule)
        );

        return "user/reservation-form";
    }

    @PostMapping("/reservation/creer")
    public String creer(
            @RequestParam Long idVehicule,
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            Client client = clientConnecte(authentication);

            reservationService.creerReservationClient(
                    client,
                    idVehicule,
                    dateDebut,
                    dateFin
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Votre demande de réservation a été enregistrée."
            );

            return "redirect:/mes-reservations";

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    ex.getMessage()
            );
            return "redirect:/reservation/nouvelle/" + idVehicule;
        }
    }

    @GetMapping("/mes-reservations")
    public String mesReservations(
            Authentication authentication,
            Model model) {

        Client client = clientConnecte(authentication);

        model.addAttribute(
                "reservations",
                reservationService.getReservationsByClient(
                        client.getIdClient()
                )
        );

        return "user/reservations";
    }

    @PostMapping("/mes-reservations/annuler/{id}")
    public String annuler(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            Client client = clientConnecte(authentication);

            reservationService.annulerReservationClient(
                    id,
                    client.getIdClient()
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "La réservation a été annulée."
            );

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    ex.getMessage()
            );
        }

        return "redirect:/mes-reservations";
    }
}
