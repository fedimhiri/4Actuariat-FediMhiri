package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.request.EquipeRequest;
import tn.esprit.backend.dto.response.EquipeResponse;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;

import static org.junit.jupiter.api.Assertions.*;

class EquipeMapperTest {

    @Test
    void shouldMapNewEquipe() {
        EquipeRequest request =
                new EquipeRequest(10L, "Equipe DevOps", "Cloud", null);

        Equipe result = EquipeMapper.toNewEntity(request);

        assertNull(result.getId());
        assertEquals("Equipe DevOps", result.getNom());
        assertEquals("Cloud", result.getSpecialite());
        assertNull(result.getEntreprise());
    }

    @Test
    void shouldMapExistingEquipeWithEntreprise() {
        EquipeRequest request = new EquipeRequest(
                1L, "Equipe Java", "Backend",
                new EquipeRequest.EntrepriseRef(2L));

        Equipe result = EquipeMapper.toEntity(request);

        assertEquals(1L, result.getId());
        assertEquals("Equipe Java", result.getNom());
        assertEquals("Backend", result.getSpecialite());
        assertEquals(2L, result.getEntreprise().getId());
    }

    @Test
    void shouldMapResponseWithEntreprise() {
        Entreprise entreprise = Entreprise.builder()
                .id(2L)
                .nom("ESPRIT")
                .adresse("Tunis")
                .build();

        Equipe equipe = Equipe.builder()
                .id(1L)
                .nom("Equipe Java")
                .specialite("Backend")
                .entreprise(entreprise)
                .build();

        EquipeResponse response = EquipeMapper.toResponse(equipe);

        assertEquals(1L, response.id());
        assertEquals("Equipe Java", response.nom());
        assertEquals("Backend", response.specialite());
        assertEquals(2L, response.entreprise().id());
        assertEquals("ESPRIT", response.entreprise().nom());
    }

    @Test
    void shouldMapResponseWithoutEntreprise() {
        Equipe equipe = Equipe.builder().id(1L).build();

        EquipeResponse response = EquipeMapper.toResponse(equipe);

        assertEquals(1L, response.id());
        assertNull(response.entreprise());
    }

    @Test
    void shouldReturnNullForNullEntity() {
        assertNull(EquipeMapper.toResponse(null));
    }
}
