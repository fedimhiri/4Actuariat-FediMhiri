package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.request.ProjetRequest;
import tn.esprit.backend.dto.response.ProjetResponse;
import tn.esprit.backend.mapper.ProjetMapper;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
public class ProjetController {

    private final IProjetService projetService;

    @PostMapping("/add")
    public ProjetResponse addProjet(@RequestBody ProjetRequest request) {
        return ProjetMapper.toResponse(
                projetService.addProjet(ProjetMapper.toNewEntity(request)));
    }

    @PutMapping("/update")
    public ProjetResponse updateProjet(@RequestBody ProjetRequest request) {
        return ProjetMapper.toResponse(
                projetService.updateProjet(ProjetMapper.toEntity(request)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetResponse getProjetById(@PathVariable Long id) {
        return ProjetMapper.toResponse(
                projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetResponse> getAllProjets() {
        return projetService.getAllProjets()
                .stream()
                .map(ProjetMapper::toResponse)
                .toList();
    }
}
