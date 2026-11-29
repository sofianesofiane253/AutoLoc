
package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.dto.InscriptionRequest;
import fr.ece.autoloc.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthPageController {

    private final AuthService authService;

    public AuthPageController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String login(
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String logout,
            @RequestParam(required = false) String registered,
            Model model) {

        if (error != null) {
            model.addAttribute("loginError",
                    "Email ou mot de passe incorrect.");
        }

        if (logout != null) {
            model.addAttribute("logoutMessage",
                    "Vous êtes déconnecté.");
        }

        if (registered != null) {
            model.addAttribute("successMessage",
                    "Inscription réussie. Vous pouvez vous connecter.");
        }

        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("inscriptionRequest", new InscriptionRequest());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(
            @Valid @ModelAttribute("inscriptionRequest")
            InscriptionRequest request,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "register";
        }

        try {
            authService.inscrire(request);
            return "redirect:/login?registered";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("formError", ex.getMessage());
            return "register";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }

        boolean admin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        return admin
                ? "redirect:/admin/dashboard"
                : "redirect:/user/dashboard";
    }

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user/dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/dashboard";
    }
}
