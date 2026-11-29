
package fr.ece.autoloc.config;

import fr.ece.autoloc.domain.CompteUtilisateur;
import fr.ece.autoloc.domain.RoleCompte;
import fr.ece.autoloc.repository.CompteUtilisateurRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminAccountInitializer {

    private static final String ADMIN_EMAIL = "admin@autoloc.com";
    private static final String ADMIN_PASSWORD = "Admin123";

    @Bean
    CommandLineRunner createInitialAdmin(
            CompteUtilisateurRepository repository,
            PasswordEncoder encoder) {

        return args -> {

            CompteUtilisateur admin = repository
                    .findByEmailIgnoreCase(ADMIN_EMAIL)
                    .orElseGet(CompteUtilisateur::new);

            admin.setEmail(ADMIN_EMAIL);
            admin.setMotDePasse(encoder.encode(ADMIN_PASSWORD));
            admin.setRole(RoleCompte.ADMIN);
            admin.setActif(true);

            repository.save(admin);

            System.out.println("ADMINISTRATEUR PAR DEFAUT INITIALISE");
            System.out.println("Email : " + ADMIN_EMAIL);
        };
    }
}
