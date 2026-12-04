package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    @Test
    void addProjet_shouldSaveAndReturnProjet() {
        Projet p = new Projet();
        p.setSujet("Gestion de projets");
        when(projetRepository.save(p)).thenReturn(p);

        Projet result = projetService.addProjet(p);

        assertEquals("Gestion de projets", result.getSujet());
        verify(projetRepository, times(1)).save(p);
    }

    @Test
    void updateProjet_shouldSaveAndReturnProjet() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("Nouveau sujet");
        when(projetRepository.save(p)).thenReturn(p);

        Projet result = projetService.updateProjet(p);

        assertEquals("Nouveau sujet", result.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void deleteProjet_shouldCallDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetById_shouldReturnProjetWhenFound() {
        Projet p = new Projet();
        p.setId(1L);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));

        Projet result = projetService.getProjetById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getProjetById_shouldReturnNullWhenNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_shouldReturnList() {
        when(projetRepository.findAll()).thenReturn(Arrays.asList(new Projet(), new Projet()));

        List<Projet> result = projetService.getAllProjets();

        assertEquals(2, result.size());
        verify(projetRepository).findAll();
    }
}
