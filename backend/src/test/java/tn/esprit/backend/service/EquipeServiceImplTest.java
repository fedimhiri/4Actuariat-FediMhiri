package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipeServiceImplTest {

    private EquipeRepository equipeRepository;
    private EntrepriseRepository entrepriseRepository;
    private ProjetRepository projetRepository;
    private EquipeServiceImpl service;
    private Equipe equipe;
    private Entreprise entreprise;
    private Projet projet;

    @BeforeEach
    void setUp() {
        equipeRepository = mock(EquipeRepository.class);
        entrepriseRepository = mock(EntrepriseRepository.class);
        projetRepository = mock(ProjetRepository.class);

        service = new EquipeServiceImpl(
                equipeRepository,
                entrepriseRepository,
                projetRepository);

        equipe = Equipe.builder()
                .id(1L)
                .nom("Equipe DevOps")
                .specialite("Cloud")
                .build();

        entreprise = Entreprise.builder()
                .id(2L)
                .nom("ESPRIT")
                .build();

        projet = Projet.builder()
                .id(3L)
                .sujet("CI/CD")
                .build();
    }

    @Test
    void shouldAddEquipeWithoutEntreprise() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, service.addEquipe(equipe));

        verify(equipeRepository).save(equipe);
    }

    @Test
    void shouldAddEquipeWithEntreprise() {
        Entreprise reference = Entreprise.builder().id(2L).build();
        equipe.setEntreprise(reference);

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(entreprise, service.addEquipe(equipe).getEntreprise());
    }

    @Test
    void shouldRejectEntrepriseWithoutId() {
        equipe.setEntreprise(new Entreprise());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.addEquipe(equipe));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verify(equipeRepository, never()).save(any());
    }

    @Test
    void shouldRejectUnknownEntreprise() {
        equipe.setEntreprise(entreprise);

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.addEquipe(equipe));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(equipeRepository, never()).save(any());
    }

    @Test
    void shouldUpdateEquipeAndPreserveProjects() {
        equipe.getProjets().add(projet);

        Equipe update = Equipe.builder()
                .id(1L)
                .nom("Equipe Backend")
                .specialite("Java")
                .entreprise(entreprise)
                .build();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.updateEquipe(update);

        assertEquals("Equipe Backend", result.getNom());
        assertEquals("Java", result.getSpecialite());
        assertSame(entreprise, result.getEntreprise());
        assertTrue(result.getProjets().contains(projet));
    }

    @Test
    void shouldRejectUpdateWithoutId() {
        equipe.setId(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateEquipe(equipe));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verify(equipeRepository, never()).save(any());
    }

    @Test
    void shouldRejectUpdateOfUnknownEquipe() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateEquipe(equipe));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void shouldDeleteEquipe() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void shouldGetEquipeById() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        assertEquals(equipe, service.getEquipeById(1L));
    }

    @Test
    void shouldReturnNullForUnknownEquipe() {
        when(equipeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(service.getEquipeById(99L));
    }

    @Test
    void shouldGetAllEquipes() {
        when(equipeRepository.findAll())
                .thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getAllEquipes());
    }

    @Test
    void shouldGetEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(2L))
                .thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getEquipesByEntreprise(2L));
        verify(equipeRepository).findByEntrepriseId(2L);
    }

    @Test
    void shouldAssignEquipeToEntreprise() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToEntreprise(1L, 2L);

        assertEquals(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void shouldAssignEquipeToProjet() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L))
                .thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToProjet(1L, 3L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void shouldRejectUnknownProjet() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.assignEquipeToProjet(1L, 99L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(equipeRepository, never()).save(any());
    }

    @Test
    void shouldRejectAssignmentToUnknownEquipe() {
        when(equipeRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.assignEquipeToEntreprise(99L, 2L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
