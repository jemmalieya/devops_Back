package tn.esprit.backend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ProjetDetailleCreateDTO {

    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;
}