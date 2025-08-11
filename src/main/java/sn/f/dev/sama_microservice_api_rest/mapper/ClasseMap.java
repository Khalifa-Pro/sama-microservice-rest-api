package sn.f.dev.sama_microservice_api_rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import sn.f.dev.sama_microservice_api_rest.dto.ClasseDto;
import sn.f.dev.sama_microservice_api_rest.entity.Classe;

@Mapper(componentModel = "spring")
public interface ClasseMap {

    @Mapping(source = "sector.id", target = "sectorId")
    ClasseDto toDto(Classe entity);

    @Mapping(source = "sectorId", target = "sector.id")
    Classe toEntity(ClasseDto dto);
}
