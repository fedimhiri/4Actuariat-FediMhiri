package tn.esprit.backend.dto.response;

public record EquipeResponse(
        Long id,
        String nom,
        String specialite,
        EntrepriseResponse entreprise
) {
}
