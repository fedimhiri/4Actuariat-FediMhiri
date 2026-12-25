package tn.esprit.backend.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

public record EquipeRequest(
        Long id,
        String nom,
        String specialite,
        EntrepriseRef entreprise
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record EntrepriseRef(Long id) {
    }
}
