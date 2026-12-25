package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EntrepriseServiceImplTest {

    private EntrepriseRepository repository;
    private EntrepriseServiceImpl service;
    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        repository = mock(EntrepriseRepository.class);
        service = new EntrepriseServiceImpl(repository);

        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("ESPRIT");
        entreprise.setAdresse("Tunis");
    }

    @Test
    void shouldAddEntreprise() {
        when(repository.save(entreprise)).thenReturn(entreprise);

        Entreprise result = service.addEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(repository).save(entreprise);
    }

    @Test
    void shouldUpdateEntreprise() {
        entreprise.setNom("ESPRIT Updated");

        when(repository.save(entreprise)).thenReturn(entreprise);

        Entreprise result = service.updateEntreprise(entreprise);

        assertEquals("ESPRIT Updated", result.getNom());
        verify(repository).save(entreprise);
    }

    @Test
    void shouldDeleteEntreprise() {
        service.deleteEntreprise(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void shouldFindEntrepriseById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(entreprise));

        Entreprise result = service.getEntrepriseById(1L);

        assertSame(entreprise, result);
        verify(repository).findById(1L);
    }

    @Test
    void shouldReturnNullWhenEntrepriseNotFound() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(99L));
        verify(repository).findById(99L);
    }

    @Test
    void shouldReturnAllEntreprises() {
        when(repository.findAll())
                .thenReturn(List.of(entreprise));

        List<Entreprise> result = service.getAllEntreprises();

        assertEquals(1, result.size());
        assertEquals("ESPRIT", result.get(0).getNom());
        verify(repository).findAll();
    }
}
