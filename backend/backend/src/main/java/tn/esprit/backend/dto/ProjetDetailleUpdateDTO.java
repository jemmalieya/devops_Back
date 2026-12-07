package tn.esprit.backend.dto;

import java.time.LocalDate;

public class ProjetDetailleUpdateDTO {

    private Long id;
    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;

    public ProjetDetailleUpdateDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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