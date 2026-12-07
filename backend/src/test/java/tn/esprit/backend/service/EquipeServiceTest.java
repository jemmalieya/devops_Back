package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EquipeServiceTest {

    @Autowired
    private IEquipeService equipeService;

    @Autowired
    private IEntrepriseService entrepriseService;

    @Autowired
    private IProjetService projetService;

    private Equipe createEquipe() {

        Equipe equipe = new Equipe();
        equipe.setNom("Equipe Test");
        equipe.setSpecialite("Java");

        return equipeService.addEquipe(equipe);
    }

    @Test
    void testCrudEquipe() {

        // Ajouter
        Equipe saved = createEquipe();

        assertNotNull(saved.getId());

        Long id = saved.getId();

        // Recuperer
        Equipe found = equipeService.getEquipeById(id);

        assertEquals("Equipe Test", found.getNom());
        assertEquals("Java", found.getSpecialite());

        // Modifier
        found.setNom("Equipe Modifiee");
        found.setSpecialite("DevOps");

        Equipe updated = equipeService.updateEquipe(found);

        assertEquals("Equipe Modifiee", updated.getNom());
        assertEquals("DevOps", updated.getSpecialite());

        // Recuperer toutes les equipes
        assertTrue(
                equipeService.getAllEquipes()
                        .stream()
                        .anyMatch(e -> id.equals(e.getId()))
        );

        // Supprimer
        equipeService.deleteEquipe(id);

        assertFalse(
                equipeService.getAllEquipes()
                        .stream()
                        .anyMatch(e -> id.equals(e.getId()))
        );
    }

    @Test
    void testAssignEquipeToEntreprise() {

        Equipe equipe = createEquipe();

        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Entreprise Test");
        entreprise.setAdresse("Tunis");

        Entreprise savedEntreprise =
                entrepriseService.addEntreprise(entreprise);

        Equipe result =
                equipeService.assignEquipeToEntreprise(
                        equipe.getId(),
                        savedEntreprise.getId()
                );

        assertNotNull(result);
        assertEquals(equipe.getId(), result.getId());

        assertTrue(
                equipeService
                        .getEquipesByEntreprise(
                                savedEntreprise.getId())
                        .stream()
                        .anyMatch(e ->
                                equipe.getId().equals(e.getId()))
        );
    }

    @Test
    void testAssignEquipeToProjet() {

        Equipe equipe = createEquipe();

        Projet projet = new Projet();
        projet.setSujet("Projet DevOps");

        Projet savedProjet =
                projetService.addProjet(projet);

        Equipe result =
                equipeService.assignEquipeToProjet(
                        equipe.getId(),
                        savedProjet.getId()
                );

        assertNotNull(result);
        assertEquals(equipe.getId(), result.getId());
    }
}