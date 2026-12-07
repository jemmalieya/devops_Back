package tn.esprit.backend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ProjetDetailleUpdateDTO extends ProjetDetailleCreateDTO {

    private Long id;
}