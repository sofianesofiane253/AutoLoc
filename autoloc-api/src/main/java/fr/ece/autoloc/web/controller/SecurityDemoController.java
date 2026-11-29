package fr.ece.autoloc.web.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.repository.VehiculeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class SecurityDemoController {
    @GetMapping("/api/public/ping")
    public String publicPing() {
        return "Public endpoint is reachable";
    }
    @GetMapping("/api/hello")
    public String hello() {
        return "Hello, authenticated user";
    }
    @GetMapping("/api/admin/report")
    public String adminReport() {
        return "Confidential admin report";
    }
}