package sn.f.dev.sama_microservice_api_rest.service.implementation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.f.dev.sama_microservice_api_rest.dto.SectorDto;
import sn.f.dev.sama_microservice_api_rest.entity.Sector;
import sn.f.dev.sama_microservice_api_rest.mapper.SectorMap;
import sn.f.dev.sama_microservice_api_rest.repo.SectorRepo;
import sn.f.dev.sama_microservice_api_rest.service.ISector;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SectorImpl implements ISector {

    private final SectorRepo sectorRepository;
    private final SectorMap sectorMap;

    @Override
    public String saveSector(SectorDto sectorDto) {
        Sector sector = sectorMap.toEntity(sectorDto);
        sectorRepository.save(sector);
        return "Secteur enregistré avec succès";
    }

    @Override
    public SectorDto getSectorById(Long idSector) {
        Sector sector = sectorRepository.findById(idSector)
                .orElseThrow(() -> new RuntimeException("Sector not found"));
        return sectorMap.toDto(sector);
    }

    @Override
    public boolean deleteSectorById(Long id) {
        if (sectorRepository.existsById(id)) {
            sectorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateSectorById(SectorDto sectorDto, Long idSector) {
        return sectorRepository.findById(idSector).map(existing -> {
            existing.setName(sectorDto.getName());
            sectorRepository.save(existing);
            return true;
        }).orElse(false);
    }

    @Override
    public List<SectorDto> liste() {
        return sectorRepository.findAll()
                .stream()
                .map(sectorMap::toDto)
                .collect(Collectors.toList());
    }
}
