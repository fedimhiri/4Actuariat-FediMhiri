package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.request.ProjetRequest;
import tn.esprit.backend.dto.response.ProjetResponse;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.*;

class ProjetMapperTest {

    @Test
    void shouldMapNewProjet() {
        ProjetRequest request = new ProjetRequest(99L, "DevOps");

        Projet result = ProjetMapper.toNewEntity(request);

        assertNull(result.getId());
        assertEquals("DevOps", result.getSujet());
        assertNotNull(result.getEquipes());
        assertNotNull(result.getProjetsDetailles());
    }

    @Test
    void shouldMapExistingProjet() {
        ProjetRequest request = new ProjetRequest(1L, "CI/CD");

        Projet result = ProjetMapper.toEntity(request);

        assertEquals(1L, result.getId());
        assertEquals("CI/CD", result.getSujet());
    }

    @Test
    void shouldMapProjetResponse() {
        Projet projet = Projet.builder()
                .id(1L)
                .sujet("Kubernetes")
                .build();

        ProjetResponse result = ProjetMapper.toResponse(projet);

        assertEquals(1L, result.id());
        assertEquals("Kubernetes", result.sujet());
    }

    @Test
    void shouldReturnNullForNullProjet() {
        assertNull(ProjetMapper.toResponse(null));
    }
}
