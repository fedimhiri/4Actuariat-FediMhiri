package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.request.ProjetRequest;
import tn.esprit.backend.dto.response.ProjetResponse;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetControllerTest {

    private IProjetService service;
    private ProjetController controller;
    private Projet projet;

    @BeforeEach
    void setUp() {
        service = mock(IProjetService.class);
        controller = new ProjetController(service);

        projet = Projet.builder()
                .id(1L)
                .sujet("DevOps")
                .build();
    }

    @Test
    void shouldAddProjet() {
        ProjetRequest request = new ProjetRequest(99L, "DevOps");

        when(service.addProjet(any(Projet.class)))
                .thenReturn(projet);

        ProjetResponse response = controller.addProjet(request);

        assertEquals(1L, response.id());
        assertEquals("DevOps", response.sujet());

        ArgumentCaptor<Projet> captor =
                ArgumentCaptor.forClass(Projet.class);

        verify(service).addProjet(captor.capture());

        assertNull(captor.getValue().getId());
        assertEquals("DevOps", captor.getValue().getSujet());
    }

    @Test
    void shouldUpdateProjet() {
        ProjetRequest request = new ProjetRequest(1L, "DevOps");

        when(service.updateProjet(any(Projet.class)))
                .thenReturn(projet);

        ProjetResponse response = controller.updateProjet(request);

        assertEquals(1L, response.id());
        assertEquals("DevOps", response.sujet());

        ArgumentCaptor<Projet> captor =
                ArgumentCaptor.forClass(Projet.class);

        verify(service).updateProjet(captor.capture());

        assertEquals(1L, captor.getValue().getId());
    }

    @Test
    void shouldDeleteProjet() {
        controller.deleteProjet(1L);

        verify(service).deleteProjet(1L);
    }

    @Test
    void shouldGetProjetById() {
        when(service.getProjetById(1L)).thenReturn(projet);

        ProjetResponse response = controller.getProjetById(1L);

        assertEquals(1L, response.id());
        assertEquals("DevOps", response.sujet());
    }

    @Test
    void shouldReturnNullForUnknownProjet() {
        when(service.getProjetById(99L)).thenReturn(null);

        assertNull(controller.getProjetById(99L));
    }

    @Test
    void shouldGetAllProjets() {
        when(service.getAllProjets())
                .thenReturn(List.of(projet));

        List<ProjetResponse> response = controller.getAllProjets();

        assertEquals(1, response.size());
        assertEquals("DevOps", response.get(0).sujet());
    }
}
