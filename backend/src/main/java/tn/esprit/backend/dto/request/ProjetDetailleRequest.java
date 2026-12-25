package tn.esprit.backend.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

public record ProjetDetailleRequest(
        Long id,
        String description,
        String technologie,
        Double coutProvisoire,
        LocalDate dateDebut,
        ProjetRef projet
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ProjetRef(Long id) {
    }
}
