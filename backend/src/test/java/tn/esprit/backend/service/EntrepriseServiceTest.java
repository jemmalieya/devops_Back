package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.backend.entity.Entreprise;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EntrepriseServiceTest {

    @Autowired
    private IEntrepriseService entrepriseService;

    @Test
    void testCrudEntreprise() {

        // Ajouter
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Entreprise Test");
        entreprise.setAdresse("Tunis");

        Entreprise saved =
                entrepriseService.addEntreprise(entreprise);

        assertNotNull(saved.getId());

        Long id = saved.getId();

        // Recuperer par ID
        Entreprise found =
                entrepriseService.getEntrepriseById(id);

        assertEquals("Entreprise Test", found.getNom());
        assertEquals("Tunis", found.getAdresse());

        // Modifier
        found.setNom("Entreprise Modifiee");
        found.setAdresse("Sfax");

        Entreprise updated =
                entrepriseService.updateEntreprise(found);

        assertEquals("Entreprise Modifiee", updated.getNom());
        assertEquals("Sfax", updated.getAdresse());

        // Recuperer toutes les entreprises
        assertTrue(
                entrepriseService.getAllEntreprises()
                        .stream()
                        .anyMatch(e -> id.equals(e.getId()))
        );

        // Supprimer
        entrepriseService.deleteEntreprise(id);

        assertFalse(
                entrepriseService.getAllEntreprises()
                        .stream()
                        .anyMatch(e -> id.equals(e.getId()))
        );
    }
}