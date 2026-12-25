package tn.esprit.backend.dto.request;

public record EntrepriseRequest(
    Long id,
    String nom,
    String adresse
) {
}
