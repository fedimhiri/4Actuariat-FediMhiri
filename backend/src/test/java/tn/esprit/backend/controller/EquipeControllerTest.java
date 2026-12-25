package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.request.EquipeRequest;
import tn.esprit.backend.dto.response.EquipeResponse;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipeControllerTest {

    private IEquipeService service;
    private EquipeController controller;
    private Equipe equipe;

    @BeforeEach
    void setUp() {
        service = mock(IEquipeService.class);
        controller = new EquipeController(service);

        equipe = Equipe.builder()
                .id(1L)
                .nom("Equipe DevOps")
                .specialite("Cloud")
                .build();
    }

    @Test
    void shouldAddEquipe() {
        EquipeRequest request =
                new EquipeRequest(99L, "Equipe DevOps", "Cloud", null);

        when(service.addEquipe(any(Equipe.class))).thenReturn(equipe);

        EquipeResponse response = controller.addEquipe(request);

        assertEquals(1L, response.id());
        assertEquals("Equipe DevOps", response.nom());

        ArgumentCaptor<Equipe> captor =
                ArgumentCaptor.forClass(Equipe.class);
        verify(service).addEquipe(captor.capture());

        assertNull(captor.getValue().getId());
        assertEquals("Cloud", captor.getValue().getSpecialite());
    }

    @Test
    void shouldUpdateEquipe() {
        EquipeRequest request =
                new EquipeRequest(1L, "Equipe DevOps", "Cloud", null);

        when(service.updateEquipe(any(Equipe.class))).thenReturn(equipe);

        EquipeResponse response = controller.updateEquipe(request);

        assertEquals(1L, response.id());

        ArgumentCaptor<Equipe> captor =
                ArgumentCaptor.forClass(Equipe.class);
        verify(service).updateEquipe(captor.capture());

        assertEquals(1L, captor.getValue().getId());
    }

    @Test
    void shouldDeleteEquipe() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void shouldGetEquipeById() {
        when(service.getEquipeById(1L)).thenReturn(equipe);

        assertEquals(1L, controller.getEquipeById(1L).id());
    }

    @Test
    void shouldReturnNullForUnknownEquipe() {
        when(service.getEquipeById(99L)).thenReturn(null);

        assertNull(controller.getEquipeById(99L));
    }

    @Test
    void shouldGetAllEquipes() {
        when(service.getAllEquipes()).thenReturn(List.of(equipe));

        List<EquipeResponse> response = controller.getAllEquipes();

        assertEquals(1, response.size());
        assertEquals("Equipe DevOps", response.get(0).nom());
    }

    @Test
    void shouldGetEquipesByEntreprise() {
        when(service.getEquipesByEntreprise(2L))
                .thenReturn(List.of(equipe));

        List<EquipeResponse> response =
                controller.getEquipesByEntreprise(2L);

        assertEquals(1, response.size());
        assertEquals(1L, response.get(0).id());

        verify(service).getEquipesByEntreprise(2L);
    }

    @Test
    void shouldAssignEquipeToEntreprise() {
        equipe.setEntreprise(Entreprise.builder()
                .id(2L)
                .nom("ESPRIT")
                .build());

        when(service.assignEquipeToEntreprise(1L, 2L))
                .thenReturn(equipe);

        EquipeResponse response =
                controller.assignEquipeToEntreprise(1L, 2L);

        assertEquals(2L, response.entreprise().id());
        assertEquals("ESPRIT", response.entreprise().nom());
    }

    @Test
    void shouldAssignEquipeToProjet() {
        when(service.assignEquipeToProjet(1L, 3L))
                .thenReturn(equipe);

        EquipeResponse response =
                controller.assignEquipeToProjet(1L, 3L);

        assertEquals(1L, response.id());
        verify(service).assignEquipeToProjet(1L, 3L);
    }
}
