package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    private final EquipeRepository equipeRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final ProjetRepository projetRepository;

    @Override
    @Transactional
    public Equipe addEquipe(Equipe equipe) {
        equipe.setEntreprise(
                resolveEntreprise(equipe.getEntreprise())
        );

        return equipeRepository.save(equipe);
    }

    @Override
    @Transactional
    public Equipe updateEquipe(Equipe equipe) {

        if (equipe.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Identifiant equipe obligatoire"
            );
        }

        Equipe existing = requireEquipe(equipe.getId());

        existing.setNom(equipe.getNom());
        existing.setSpecialite(equipe.getSpecialite());
        existing.setEntreprise(
                resolveEntreprise(equipe.getEntreprise())
        );

        return equipeRepository.save(existing);
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

    @Override
    public Equipe getEquipeById(Long id) {
        return equipeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Equipe> getAllEquipes() {
        return equipeRepository.findAll();
    }

    @Override
    public List<Equipe> getEquipesByEntreprise(Long entrepriseId) {
        return equipeRepository.findByEntrepriseId(entrepriseId);
    }

    @Override
    @Transactional
    public Equipe assignEquipeToEntreprise(
            Long equipeId, Long entrepriseId) {

        Equipe equipe = requireEquipe(equipeId);
        Entreprise entreprise = requireEntreprise(entrepriseId);

        equipe.setEntreprise(entreprise);

        return equipeRepository.save(equipe);
    }

    @Override
    @Transactional
    public Equipe assignEquipeToProjet(
            Long equipeId, Long projetId) {

        Equipe equipe = requireEquipe(equipeId);

        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Projet introuvable"
                ));

        equipe.getProjets().add(projet);

        return equipeRepository.save(equipe);
    }

    private Equipe requireEquipe(Long id) {
        return equipeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Equipe introuvable"
                ));
    }

    private Entreprise requireEntreprise(Long id) {
        return entrepriseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Entreprise introuvable"
                ));
    }

    private Entreprise resolveEntreprise(Entreprise entreprise) {

        if (entreprise == null) {
            return null;
        }

        if (entreprise.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Identifiant entreprise obligatoire"
            );
        }

        return requireEntreprise(entreprise.getId());
    }
}
