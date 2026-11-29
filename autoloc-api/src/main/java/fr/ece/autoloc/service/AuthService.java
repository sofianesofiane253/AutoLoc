
package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Client;
import fr.ece.autoloc.domain.CompteUtilisateur;
import fr.ece.autoloc.domain.RoleCompte;
import fr.ece.autoloc.dto.InscriptionRequest;
import fr.ece.autoloc.repository.ClientRepository;
import fr.ece.autoloc.repository.CompteUtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class AuthService {

    private final ClientRepository clientRepository;
    private final CompteUtilisateurRepository compteRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            ClientRepository clientRepository,
            CompteUtilisateurRepository compteRepository,
            PasswordEncoder passwordEncoder) {
        this.clientRepository = clientRepository;
        this.compteRepository = compteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void inscrire(InscriptionRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        String permis = request.getNumPermis().trim();

        if (compteRepository.existsByEmailIgnoreCase(email)
                || clientRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException(
                    "Cette adresse email est déjà utilisée.");
        }

        if (clientRepository.existsByNumPermis(permis)) {
            throw new IllegalArgumentException(
                    "Ce numéro de permis est déjà utilisé.");
        }

        Client client = new Client();
        client.setNom(request.getNom().trim());
        client.setPrenom(request.getPrenom().trim());
        client.setEmail(email);
        client.setTelephone(request.getTelephone().trim());
        client.setNumPermis(permis);
        client.setDateInscription(LocalDate.now());

        clientRepository.save(client);

        CompteUtilisateur compte = new CompteUtilisateur();
        compte.setEmail(email);
        compte.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        compte.setRole(RoleCompte.USER);
        compte.setClient(client);
        compte.setActif(true);

        compteRepository.save(compte);
    }
}
