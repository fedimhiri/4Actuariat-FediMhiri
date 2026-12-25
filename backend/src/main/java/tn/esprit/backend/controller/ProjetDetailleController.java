package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.request.ProjetDetailleRequest;
import tn.esprit.backend.dto.response.ProjetDetailleResponse;
import tn.esprit.backend.mapper.ProjetDetailleMapper;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleResponse addProjetDetaille(
            @RequestBody ProjetDetailleRequest request) {

        return ProjetDetailleMapper.toResponse(
                projetDetailleService.addProjetDetaille(
                        ProjetDetailleMapper.toNewEntity(request)));
    }

    @PutMapping("/update")
    public ProjetDetailleResponse updateProjetDetaille(
            @RequestBody ProjetDetailleRequest request) {

        return ProjetDetailleMapper.toResponse(
                projetDetailleService.updateProjetDetaille(
                        ProjetDetailleMapper.toEntity(request)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleResponse getProjetDetailleById(
            @PathVariable Long id) {

        return ProjetDetailleMapper.toResponse(
                projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleResponse> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles()
                .stream()
                .map(ProjetDetailleMapper::toResponse)
                .toList();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleResponse> getProjetDetaillesByProjet(
            @PathVariable Long projetId) {

        return projetDetailleService.getProjetDetaillesByProjet(projetId)
                .stream()
                .map(ProjetDetailleMapper::toResponse)
                .toList();
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleResponse assignProjetDetailleToProjet(
            @PathVariable Long projetDetailleId,
            @PathVariable Long projetId) {

        return ProjetDetailleMapper.toResponse(
                projetDetailleService.assignProjetDetailleToProjet(
                        projetDetailleId, projetId));
    }
}
