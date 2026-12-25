package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetServiceImplTest {

    private ProjetRepository repository;
    private ProjetServiceImpl service;
    private Projet projet;

    @BeforeEach
    void setUp() {
        repository = mock(ProjetRepository.class);
        service = new ProjetServiceImpl(repository);

        projet = Projet.builder()
                .id(1L)
                .sujet("Pipeline CI/CD")
                .build();
    }

    @Test
    void shouldAddProjet() {
        when(repository.save(projet)).thenReturn(projet);

        assertEquals(projet, service.addProjet(projet));

        verify(repository).save(projet);
    }

    @Test
    void shouldUpdateProjetAndPreserveRelations() {
        Equipe equipe = new Equipe();
        ProjetDetaille detail = new ProjetDetaille();

        projet.getEquipes().add(equipe);
        projet.getProjetsDetailles().add(detail);

        Projet update = Projet.builder()
                .id(1L)
                .sujet("Nouveau sujet")
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(projet));

        when(repository.save(projet)).thenReturn(projet);

        Projet result = service.updateProjet(update);

        assertEquals("Nouveau sujet", result.getSujet());
        assertTrue(result.getEquipes().contains(equipe));
        assertTrue(result.getProjetsDetailles().contains(detail));

        verify(repository).save(projet);
    }

    @Test
    void shouldRejectUpdateWithoutId() {
        projet.setId(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateProjet(projet));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());

        verify(repository, never()).save(any());
    }

    @Test
    void shouldRejectUpdateOfUnknownProjet() {
        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateProjet(projet));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(repository, never()).save(any());
    }

    @Test
    void shouldDeleteProjet() {
        service.deleteProjet(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void shouldGetProjetById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(projet));

        assertEquals(projet, service.getProjetById(1L));
    }

    @Test
    void shouldReturnNullForUnknownProjet() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
    }

    @Test
    void shouldGetAllProjets() {
        when(repository.findAll())
                .thenReturn(List.of(projet));

        assertEquals(List.of(projet), service.getAllProjets());
    }
}
