package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProjetServiceTest {

    @Autowired
    private IProjetService projetService;

    @Test
    void testCrudProjet() {

        // Ajouter
        Projet projet = new Projet();
        projet.setSujet("Projet Java");

        Projet saved = projetService.addProjet(projet);

        assertNotNull(saved.getId());

        Long id = saved.getId();

        // Recuperer par ID
        Projet found = projetService.getProjetById(id);

        assertEquals("Projet Java", found.getSujet());

        // Modifier
        found.setSujet("Projet DevOps");

        Projet updated = projetService.updateProjet(found);

        assertEquals("Projet DevOps", updated.getSujet());

        // Recuperer tous les projets
        assertTrue(
                projetService.getAllProjets()
                        .stream()
                        .anyMatch(p -> id.equals(p.getId()))
        );

        // Supprimer
        projetService.deleteProjet(id);

        assertFalse(
                projetService.getAllProjets()
                        .stream()
                        .anyMatch(p -> id.equals(p.getId()))
        );
    }
}