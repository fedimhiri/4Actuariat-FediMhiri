package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetDetailleServiceImplTest {

    private ProjetDetailleRepository repository;
    private ProjetRepository projetRepository;
    private ProjetDetailleServiceImpl service;
    private ProjetDetaille detail;
    private Projet projet;

    @BeforeEach
    void setUp() {
        repository = mock(ProjetDetailleRepository.class);
        projetRepository = mock(ProjetRepository.class);

        service = new ProjetDetailleServiceImpl(
                repository, projetRepository);

        projet = Projet.builder()
                .id(2L)
                .sujet("DevOps")
                .build();

        detail = ProjetDetaille.builder()
                .id(1L)
                .description("Pipeline")
                .technologie("Jenkins")
                .coutProvisoire(1500.0)
                .dateDebut(LocalDate.of(2026, 12, 25))
                .build();
    }

    @Test
    void shouldAddDetailWithoutProjet() {
        when(repository.save(detail)).thenReturn(detail);

        assertEquals(detail, service.addProjetDetaille(detail));
        verify(repository).save(detail);
    }

    @Test
    void shouldAddDetailWithProjet() {
        detail.setProjet(Projet.builder().id(2L).build());

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(repository.save(detail)).thenReturn(detail);

        assertSame(projet, service.addProjetDetaille(detail).getProjet());
    }

    @Test
    void shouldRejectProjetWithoutId() {
        detail.setProjet(new Projet());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.addProjetDetaille(detail));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldRejectUnknownProjet() {
        detail.setProjet(projet);

        when(projetRepository.findById(2L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.addProjetDetaille(detail));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldUpdateDetail() {
        ProjetDetaille update = ProjetDetaille.builder()
                .id(1L)
                .description("Deploiement")
                .technologie("Kubernetes")
                .coutProvisoire(2500.0)
                .dateDebut(LocalDate.of(2026, 12, 26))
                .projet(projet)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(detail));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(repository.save(detail)).thenReturn(detail);

        ProjetDetaille result = service.updateProjetDetaille(update);

        assertEquals("Deploiement", result.getDescription());
        assertEquals("Kubernetes", result.getTechnologie());
        assertEquals(2500.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 26), result.getDateDebut());
        assertSame(projet, result.getProjet());
    }

    @Test
    void shouldRemoveProjetDuringUpdate() {
        detail.setProjet(projet);

        ProjetDetaille update = ProjetDetaille.builder()
                .id(1L)
                .description("Sans projet")
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(detail));

        when(repository.save(detail)).thenReturn(detail);

        assertNull(service.updateProjetDetaille(update).getProjet());
    }

    @Test
    void shouldRejectUpdateWithoutId() {
        detail.setId(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateProjetDetaille(detail));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldRejectUpdateOfUnknownDetail() {
        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateProjetDetaille(detail));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void shouldDeleteDetail() {
        service.deleteProjetDetaille(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void shouldGetDetailById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(detail));

        assertEquals(detail, service.getProjetDetailleById(1L));
    }

    @Test
    void shouldReturnNullForUnknownDetail() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void shouldGetAllDetails() {
        when(repository.findAll()).thenReturn(List.of(detail));

        assertEquals(List.of(detail), service.getAllProjetsDetailles());
    }

    @Test
    void shouldGetDetailsByProjet() {
        when(repository.findByProjetId(2L))
                .thenReturn(List.of(detail));

        assertEquals(
                List.of(detail),
                service.getProjetDetaillesByProjet(2L));
    }

    @Test
    void shouldAssignDetailToProjet() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(detail));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(repository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                service.assignProjetDetailleToProjet(1L, 2L);

        assertEquals(projet, result.getProjet());
        verify(repository).save(detail);
    }

    @Test
    void shouldRejectAssignmentOfUnknownDetail() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.assignProjetDetailleToProjet(99L, 2L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldRejectAssignmentToUnknownProjet() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(detail));

        when(projetRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.assignProjetDetailleToProjet(1L, 99L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(repository, never()).save(any());
    }
}
