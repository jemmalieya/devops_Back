package tn.esprit.backend.dto;

public class EquipeCreateDTO {

    private String nom;
    private String specialite;

    public EquipeCreateDTO() {
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
}