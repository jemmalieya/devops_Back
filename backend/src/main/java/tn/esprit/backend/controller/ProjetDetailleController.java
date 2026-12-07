package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleCreateDTO;
import tn.esprit.backend.dto.ProjetDetailleUpdateDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(
            @RequestBody ProjetDetailleCreateDTO dto) {

        ProjetDetaille projetDetaille = new ProjetDetaille();

        projetDetaille.setDescription(dto.getDescription());
        projetDetaille.setTechnologie(dto.getTechnologie());
        projetDetaille.setCoutProvisoire(dto.getCoutProvisoire());
        projetDetaille.setDateDebut(dto.getDateDebut());

        return projetDetailleService.addProjetDetaille(projetDetaille);
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(
            @RequestBody ProjetDetailleUpdateDTO dto) {

        ProjetDetaille projetDetaille =
                projetDetailleService.getProjetDetailleById(dto.getId());

        projetDetaille.setDescription(dto.getDescription());
        projetDetaille.setTechnologie(dto.getTechnologie());
        projetDetaille.setCoutProvisoire(dto.getCoutProvisoire());
        projetDetaille.setDateDebut(dto.getDateDebut());

        return projetDetailleService.updateProjetDetaille(projetDetaille);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(
            @PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(
            @PathVariable Long projetDetailleId,
            @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(
                projetDetailleId, projetId);
    }
}