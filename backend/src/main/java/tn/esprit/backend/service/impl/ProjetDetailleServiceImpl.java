package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    private final ProjetDetailleRepository projetDetailleRepository;
    private final ProjetRepository projetRepository;

    @Override
    @Transactional
    public ProjetDetaille addProjetDetaille(ProjetDetaille detail) {
        detail.setProjet(resolveProjet(detail.getProjet()));
        return projetDetailleRepository.save(detail);
    }

    @Override
    @Transactional
    public ProjetDetaille updateProjetDetaille(ProjetDetaille detail) {
        if (detail.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Identifiant projet detaille obligatoire");
        }

        ProjetDetaille existing = requireDetail(detail.getId());

        existing.setDescription(detail.getDescription());
        existing.setTechnologie(detail.getTechnologie());
        existing.setCoutProvisoire(detail.getCoutProvisoire());
        existing.setDateDebut(detail.getDateDebut());
        existing.setProjet(resolveProjet(detail.getProjet()));

        return projetDetailleRepository.save(existing);
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }

    @Override
    public ProjetDetaille getProjetDetailleById(Long id) {
        return projetDetailleRepository.findById(id).orElse(null);
    }

    @Override
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleRepository.findAll();
    }

    @Override
    public List<ProjetDetaille> getProjetDetaillesByProjet(Long projetId) {
        return projetDetailleRepository.findByProjetId(projetId);
    }

    @Override
    @Transactional
    public ProjetDetaille assignProjetDetailleToProjet(
            Long projetDetailleId, Long projetId) {

        ProjetDetaille detail = requireDetail(projetDetailleId);
        Projet projet = requireProjet(projetId);

        detail.setProjet(projet);

        return projetDetailleRepository.save(detail);
    }

    private ProjetDetaille requireDetail(Long id) {
        return projetDetailleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Projet detaille introuvable"));
    }

    private Projet requireProjet(Long id) {
        return projetRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Projet introuvable"));
    }

    private Projet resolveProjet(Projet projet) {
        if (projet == null) {
            return null;
        }

        if (projet.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Identifiant projet obligatoire");
        }

        return requireProjet(projet.getId());
    }
}
