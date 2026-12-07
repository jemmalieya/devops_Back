package tn.esprit.backend.dto;

import java.time.LocalDate;

public class ProjetDetailleCreateDTO {

    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;

    public ProjetDetailleCreateDTO() {
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTechnologie() {
        return technologie;
    }

    public void setTechnologie(String technologie) {
        this.technologie = technologie;
    }

    public Double getCoutProvisoire() {
        return coutProvisoire;
    }

    public void setCoutProvisoire(Double coutProvisoire) {
        this.coutProvisoire = coutProvisoire;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }
}