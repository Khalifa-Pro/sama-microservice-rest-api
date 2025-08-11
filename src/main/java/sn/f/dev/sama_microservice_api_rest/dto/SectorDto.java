package sn.f.dev.sama_microservice_api_rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SectorDto {

    private Long id;
    private String name;
    private List<ClasseDto> classes;
}
