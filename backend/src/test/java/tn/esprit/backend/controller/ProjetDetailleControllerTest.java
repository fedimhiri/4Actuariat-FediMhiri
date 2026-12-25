package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.request.ProjetDetailleRequest;
import tn.esprit.backend.dto.response.ProjetDetailleResponse;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetDetailleControllerTest {

    private IProjetDetailleService service;
    private ProjetDetailleController controller;
    private ProjetDetaille detail;

    private static final LocalDate DATE = LocalDate.of(2026, 12, 25);

    @BeforeEach
    void setUp() {
        service = mock(IProjetDetailleService.class);
        controller = new ProjetDetailleController(service);

        detail = ProjetDetaille.builder()
                .id(1L)
                .description("Pipeline")
                .technologie("Jenkins")
                .coutProvisoire(1500.0)
                .dateDebut(DATE)
                .build();
    }

    @Test
    void shouldAddDetail() {
        ProjetDetailleRequest request = new ProjetDetailleRequest(
                99L, "Pipeline", "Jenkins", 1500.0, DATE,
                new ProjetDetailleRequest.ProjetRef(2L));

        when(service.addProjetDetaille(any(ProjetDetaille.class)))
                .thenReturn(detail);

        ProjetDetailleResponse response =
                controller.addProjetDetaille(request);

        assertEquals(1L, response.id());
        assertEquals("Pipeline", response.description());

        ArgumentCaptor<ProjetDetaille> captor =
                ArgumentCaptor.forClass(ProjetDetaille.class);

        verify(service).addProjetDetaille(captor.capture());

        assertNull(captor.getValue().getId());
        assertEquals(2L, captor.getValue().getProjet().getId());
    }

    @Test
    void shouldUpdateDetail() {
        ProjetDetailleRequest request = new ProjetDetailleRequest(
                1L, "Pipeline", "Jenkins", 1500.0, DATE, null);

        when(service.updateProjetDetaille(any(ProjetDetaille.class)))
                .thenReturn(detail);

        ProjetDetailleResponse response =
                controller.updateProjetDetaille(request);

        assertEquals(1L, response.id());

        ArgumentCaptor<ProjetDetaille> captor =
                ArgumentCaptor.forClass(ProjetDetaille.class);

        verify(service).updateProjetDetaille(captor.capture());

        assertEquals(1L, captor.getValue().getId());
    }

    @Test
    void shouldDeleteDetail() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void shouldGetDetailById() {
        when(service.getProjetDetailleById(1L)).thenReturn(detail);

        ProjetDetailleResponse response =
                controller.getProjetDetailleById(1L);

        assertEquals(1L, response.id());
        assertEquals("Jenkins", response.technologie());
    }

    @Test
    void shouldReturnNullForUnknownDetail() {
        when(service.getProjetDetailleById(99L)).thenReturn(null);

        assertNull(controller.getProjetDetailleById(99L));
    }

    @Test
    void shouldGetAllDetails() {
        when(service.getAllProjetsDetailles())
                .thenReturn(List.of(detail));

        List<ProjetDetailleResponse> response =
                controller.getAllProjetsDetailles();

        assertEquals(1, response.size());
        assertEquals(1L, response.get(0).id());
    }

    @Test
    void shouldGetDetailsByProjet() {
        when(service.getProjetDetaillesByProjet(2L))
                .thenReturn(List.of(detail));

        List<ProjetDetailleResponse> response =
                controller.getProjetDetaillesByProjet(2L);

        assertEquals(1, response.size());
        verify(service).getProjetDetaillesByProjet(2L);
    }

    @Test
    void shouldAssignDetailToProjet() {
        detail.setProjet(
                Projet.builder().id(2L).sujet("DevOps").build());

        when(service.assignProjetDetailleToProjet(1L, 2L))
                .thenReturn(detail);

        ProjetDetailleResponse response =
                controller.assignProjetDetailleToProjet(1L, 2L);

        assertEquals(2L, response.projet().id());
        assertEquals("DevOps", response.projet().sujet());
    }
}
