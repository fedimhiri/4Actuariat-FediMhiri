package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.request.EntrepriseRequest;
import tn.esprit.backend.dto.response.EntrepriseResponse;
import tn.esprit.backend.entity.Entreprise;

import static org.junit.jupiter.api.Assertions.*;

class EntrepriseMapperTest {

    @Test
    void shouldMapNewEntrepriseWithoutId() {
        EntrepriseRequest request =
                new EntrepriseRequest(10L, "ESPRIT", "Tunis");

        Entreprise result = EntrepriseMapper.toNewEntity(request);

        assertNull(result.getId());
        assertEquals("ESPRIT", result.getNom());
        assertEquals("Tunis", result.getAdresse());
        assertNotNull(result.getEquipes());
    }

    @Test
    void shouldMapEntrepriseWithId() {
        EntrepriseRequest request =
                new EntrepriseRequest(1L, "ESPRIT", "Tunis");

        Entreprise result = EntrepriseMapper.toEntity(request);

        assertEquals(1L, result.getId());
        assertEquals("ESPRIT", result.getNom());
        assertEquals("Tunis", result.getAdresse());
    }

    @Test
    void shouldMapEntityToResponse() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("ESPRIT");
        entreprise.setAdresse("Tunis");

        EntrepriseResponse result =
                EntrepriseMapper.toResponse(entreprise);

        assertEquals(
                new EntrepriseResponse(1L, "ESPRIT", "Tunis"),
                result
        );
    }

    @Test
    void shouldReturnNullWhenEntityIsNull() {
        assertNull(EntrepriseMapper.toResponse(null));
    }
}
