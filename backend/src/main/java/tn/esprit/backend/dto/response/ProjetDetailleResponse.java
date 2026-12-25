package tn.esprit.backend.dto.response;

import java.time.LocalDate;

public record ProjetDetailleResponse(
        Long id,
        String description,
        String technologie,
        Double coutProvisoire,
        LocalDate dateDebut,
        ProjetResponse projet
) {
}
