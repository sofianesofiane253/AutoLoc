
package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Employe;
import fr.ece.autoloc.repository.EmployeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeService {

    private final EmployeRepository employeRepository;

    public EmployeService(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @Transactional(readOnly = true)
    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Employe getEmployeById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Employé introuvable : " + id));
    }

    public Employe saveEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    public void deleteEmploye(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new IllegalArgumentException("Employé introuvable : " + id);
        }
        employeRepository.deleteById(id);
    }
}
