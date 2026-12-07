package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProjetDetailleServiceTest {

    @Autowired
    private IProjetDetailleService projetDetailleService;

    @Autowired
    private IProjetService projetService;

    private ProjetDetaille createProjetDetaille() {

        ProjetDetaille detail = new ProjetDetaille();

        detail.setDescription("Description Test");
        detail.setTechnologie("Java");

        return projetDetailleService.addProjetDetaille(detail);
    }

    @Test
    void testCrudProjetDetaille() {

        // Ajouter
        ProjetDetaille saved = createProjetDetaille();

        assertNotNull(saved.getId());

        Long id = saved.getId();

        // Recuperer
        ProjetDetaille found =
                projetDetailleService.getProjetDetailleById(id);

        assertEquals("Description Test", found.getDescription());
        assertEquals("Java", found.getTechnologie());

        // Modifier
        found.setDescription("Description Modifiee");
        found.setTechnologie("Spring Boot");

        ProjetDetaille updated =
                projetDetailleService.updateProjetDetaille(found);

        assertEquals(
                "Description Modifiee",
                updated.getDescription()
        );

        assertEquals("Spring Boot", updated.getTechnologie());

        // Recuperer tous les projets detailles
        assertTrue(
                projetDetailleService.getAllProjetsDetailles()
                        .stream()
                        .anyMatch(p -> id.equals(p.getId()))
        );

        // Supprimer
        projetDetailleService.deleteProjetDetaille(id);

        assertFalse(
                projetDetailleService.getAllProjetsDetailles()
                        .stream()
                        .anyMatch(p -> id.equals(p.getId()))
        );
    }

    @Test
    void testAssignProjetDetailleToProjet() {

        ProjetDetaille detail = createProjetDetaille();

        Projet projet = new Projet();
        projet.setSujet("Projet Spring Boot");

        Projet savedProjet = projetService.addProjet(projet);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(
                        detail.getId(),
                        savedProjet.getId()
                );

        assertNotNull(result);
        assertEquals(detail.getId(), result.getId());

        assertTrue(
                projetDetailleService
                        .getProjetDetaillesByProjet(
                                savedProjet.getId())
                        .stream()
                        .anyMatch(p ->
                                detail.getId().equals(p.getId()))
        );
    }
}