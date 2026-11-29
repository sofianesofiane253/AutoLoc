
package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.repository.AgenceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AgenceService {

    private final AgenceRepository agenceRepository;

    public AgenceService(AgenceRepository agenceRepository) {
        this.agenceRepository = agenceRepository;
    }

    @Transactional(readOnly = true)
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Agence introuvable : " + id));
    }

    public Agence saveAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    public void deleteAgence(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new IllegalArgumentException("Agence introuvable : " + id);
        }
        agenceRepository.deleteById(id);
    }
}
