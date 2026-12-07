
package tn.esprit.backend.dto;

public class EntrepriseCreateDTO {

    private String nom;
    private String adresse;

    public EntrepriseCreateDTO() {
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
}
