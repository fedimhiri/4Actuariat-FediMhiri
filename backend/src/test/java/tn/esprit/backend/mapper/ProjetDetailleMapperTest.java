package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.request.ProjetDetailleRequest;
import tn.esprit.backend.dto.response.ProjetDetailleResponse;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ProjetDetailleMapperTest {

    private static final LocalDate DATE = LocalDate.of(2026, 12, 25);

    @Test
    void shouldMapNewDetail() {
        ProjetDetailleRequest request = new ProjetDetailleRequest(
                99L, "Pipeline", "Docker", 1500.0, DATE, null);

        ProjetDetaille result = ProjetDetailleMapper.toNewEntity(request);

        assertNull(result.getId());
        assertEquals("Pipeline", result.getDescription());
        assertEquals("Docker", result.getTechnologie());
        assertEquals(1500.0, result.getCoutProvisoire());
        assertEquals(DATE, result.getDateDebut());
        assertNull(result.getProjet());
    }

    @Test
    void shouldMapExistingDetailWithProjet() {
        ProjetDetailleRequest request = new ProjetDetailleRequest(
                1L, "CI/CD", "Jenkins", 2000.0, DATE,
                new ProjetDetailleRequest.ProjetRef(2L));

        ProjetDetaille result = ProjetDetailleMapper.toEntity(request);

        assertEquals(1L, result.getId());
        assertEquals("CI/CD", result.getDescription());
        assertEquals(2L, result.getProjet().getId());
    }

    @Test
    void shouldMapResponseWithProjet() {
        ProjetDetaille detail = ProjetDetaille.builder()
                .id(1L)
                .description("CI/CD")
                .technologie("Jenkins")
                .coutProvisoire(2000.0)
                .dateDebut(DATE)
                .projet(Projet.builder().id(2L).sujet("DevOps").build())
                .build();

        ProjetDetailleResponse result =
                ProjetDetailleMapper.toResponse(detail);

        assertEquals(1L, result.id());
        assertEquals("CI/CD", result.description());
        assertEquals("Jenkins", result.technologie());
        assertEquals(2000.0, result.coutProvisoire());
        assertEquals(DATE, result.dateDebut());
        assertEquals(2L, result.projet().id());
        assertEquals("DevOps", result.projet().sujet());
    }

    @Test
    void shouldMapResponseWithoutProjet() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).build();

        assertNull(ProjetDetailleMapper.toResponse(detail).projet());
    }

    @Test
    void shouldReturnNullForNullEntity() {
        assertNull(ProjetDetailleMapper.toResponse(null));
    }
}
