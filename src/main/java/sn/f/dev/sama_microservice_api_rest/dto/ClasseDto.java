package sn.f.dev.sama_microservice_api_rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClasseDto {

    private Long id;
    private String nameClasse;
    private Long sectorId; // Référence au secteur

}
