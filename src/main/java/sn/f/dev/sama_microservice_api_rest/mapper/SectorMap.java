package sn.f.dev.sama_microservice_api_rest.mapper;

import org.mapstruct.Mapper;
import sn.f.dev.sama_microservice_api_rest.dto.SectorDto;
import sn.f.dev.sama_microservice_api_rest.entity.Sector;

@Mapper(componentModel = "spring")
public interface SectorMap {

    SectorDto toDto(Sector sector);

    Sector toEntity(SectorDto sectorDto);
}
