package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.backend.dto.request.EntrepriseRequest;
import tn.esprit.backend.dto.response.EntrepriseResponse;
import tn.esprit.backend.mapper.EntrepriseMapper;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
public class EntrepriseController {

    private final IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseResponse addEntreprise(
            @RequestBody EntrepriseRequest request) {

        return EntrepriseMapper.toResponse(
                entrepriseService.addEntreprise(
                        EntrepriseMapper.toNewEntity(request)
                )
        );
    }

    @PutMapping("/update")
    public EntrepriseResponse updateEntreprise(
            @RequestBody EntrepriseRequest request) {

        return EntrepriseMapper.toResponse(
                entrepriseService.updateEntreprise(
                        EntrepriseMapper.toEntity(request)
                )
        );
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseResponse getEntrepriseById(
            @PathVariable Long id) {

        return EntrepriseMapper.toResponse(
                entrepriseService.getEntrepriseById(id)
        );
    }

    @GetMapping("/all")
    public List<EntrepriseResponse> getAllEntreprises() {

        return entrepriseService.getAllEntreprises()
                .stream()
                .map(EntrepriseMapper::toResponse)
                .toList();
    }
}
