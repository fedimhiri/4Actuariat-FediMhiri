package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.dto.request.EquipeRequest;
import tn.esprit.backend.dto.response.EquipeResponse;
import tn.esprit.backend.mapper.EquipeMapper;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    private final IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeResponse addEquipe(
            @RequestBody EquipeRequest request) {

        return EquipeMapper.toResponse(
                equipeService.addEquipe(
                        EquipeMapper.toNewEntity(request)
                )
        );
    }

    @PutMapping("/update")
    public EquipeResponse updateEquipe(
            @RequestBody EquipeRequest request) {

        return EquipeMapper.toResponse(
                equipeService.updateEquipe(
                        EquipeMapper.toEntity(request)
                )
        );
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeResponse getEquipeById(
            @PathVariable Long id) {

        return EquipeMapper.toResponse(
                equipeService.getEquipeById(id)
        );
    }

    @GetMapping("/all")
    public List<EquipeResponse> getAllEquipes() {
        return equipeService.getAllEquipes()
                .stream()
                .map(EquipeMapper::toResponse)
                .toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeResponse> getEquipesByEntreprise(
            @PathVariable Long entrepriseId) {

        return equipeService.getEquipesByEntreprise(entrepriseId)
                .stream()
                .map(EquipeMapper::toResponse)
                .toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeResponse assignEquipeToEntreprise(
            @PathVariable Long equipeId,
            @PathVariable Long entrepriseId) {

        return EquipeMapper.toResponse(
                equipeService.assignEquipeToEntreprise(
                        equipeId, entrepriseId
                )
        );
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeResponse assignEquipeToProjet(
            @PathVariable Long equipeId,
            @PathVariable Long projetId) {

        return EquipeMapper.toResponse(
                equipeService.assignEquipeToProjet(
                        equipeId, projetId
                )
        );
    }
}
