package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import tn.esprit.backend.dto.request.EntrepriseRequest;
import tn.esprit.backend.dto.response.EntrepriseResponse;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EntrepriseControllerTest {

    private IEntrepriseService service;
    private EntrepriseController controller;
    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        service = mock(IEntrepriseService.class);
        controller = new EntrepriseController(service);

        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("ESPRIT");
        entreprise.setAdresse("Tunis");
    }

    @Test
    void shouldAddEntreprise() {
        EntrepriseRequest request =
                new EntrepriseRequest(10L, "ESPRIT", "Tunis");

        when(service.addEntreprise(any(Entreprise.class)))
                .thenReturn(entreprise);

        EntrepriseResponse result =
                controller.addEntreprise(request);

        assertEquals(
                new EntrepriseResponse(1L, "ESPRIT", "Tunis"),
                result
        );

        ArgumentCaptor<Entreprise> captor =
                ArgumentCaptor.forClass(Entreprise.class);

        verify(service).addEntreprise(captor.capture());

        assertNull(captor.getValue().getId());
        assertEquals("ESPRIT", captor.getValue().getNom());
    }

    @Test
    void shouldUpdateEntreprise() {
        EntrepriseRequest request =
                new EntrepriseRequest(1L, "ESPRIT", "Tunis");

        when(service.updateEntreprise(any(Entreprise.class)))
                .thenReturn(entreprise);

        EntrepriseResponse result =
                controller.updateEntreprise(request);

        assertEquals(1L, result.id());

        ArgumentCaptor<Entreprise> captor =
                ArgumentCaptor.forClass(Entreprise.class);

        verify(service).updateEntreprise(captor.capture());

        assertEquals(1L, captor.getValue().getId());
        assertEquals("Tunis", captor.getValue().getAdresse());
    }

    @Test
    void shouldDeleteEntreprise() {
        controller.deleteEntreprise(1L);

        verify(service).deleteEntreprise(1L);
    }

    @Test
    void shouldGetEntrepriseById() {
        when(service.getEntrepriseById(1L))
                .thenReturn(entreprise);

        EntrepriseResponse result =
                controller.getEntrepriseById(1L);

        assertEquals("ESPRIT", result.nom());
        verify(service).getEntrepriseById(1L);
    }

    @Test
    void shouldReturnNullWhenEntrepriseNotFound() {
        when(service.getEntrepriseById(99L))
                .thenReturn(null);

        assertNull(controller.getEntrepriseById(99L));
    }

    @Test
    void shouldGetAllEntreprises() {
        when(service.getAllEntreprises())
                .thenReturn(List.of(entreprise));

        List<EntrepriseResponse> result =
                controller.getAllEntreprises();

        assertEquals(1, result.size());
        assertEquals("ESPRIT", result.get(0).nom());
        verify(service).getAllEntreprises();
    }
}
