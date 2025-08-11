package sn.f.dev.sama_microservice_api_rest.service;

import org.springframework.stereotype.Service;
import sn.f.dev.sama_microservice_api_rest.dto.SectorDto;

import java.util.List;

@Service
public interface ISector {
    public String saveSector(SectorDto SectorDto);
    public SectorDto getSectorById(Long idSector);
    public boolean deleteSectorById(Long id);
    public boolean updateSectorById(SectorDto SectorDto, Long idSector);
    public List<SectorDto> liste();
}
