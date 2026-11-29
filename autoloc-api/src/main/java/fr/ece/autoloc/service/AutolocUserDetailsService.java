
package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.CompteUtilisateur;
import fr.ece.autoloc.repository.CompteUtilisateurRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutolocUserDetailsService implements UserDetailsService {

    private final CompteUtilisateurRepository compteRepository;

    public AutolocUserDetailsService(
            CompteUtilisateurRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        CompteUtilisateur compte = compteRepository
                .findByEmailIgnoreCase(email.trim())
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Aucun compte trouvé pour : " + email));

        return User.withUsername(compte.getEmail())
                .password(compte.getMotDePasse())
                .roles(compte.getRole().name())
                .disabled(!compte.isActif())
                .build();
    }
}
