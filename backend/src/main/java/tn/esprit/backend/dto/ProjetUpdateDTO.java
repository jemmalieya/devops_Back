package tn.esprit.backend.dto;

public class ProjetUpdateDTO {

    private Long id;
    private String sujet;

    public ProjetUpdateDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }
}