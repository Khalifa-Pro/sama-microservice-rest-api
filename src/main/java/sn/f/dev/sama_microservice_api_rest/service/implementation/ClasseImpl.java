package sn.f.dev.sama_microservice_api_rest.service.implementation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.f.dev.sama_microservice_api_rest.dto.ClasseDto;
import sn.f.dev.sama_microservice_api_rest.entity.Classe;
import sn.f.dev.sama_microservice_api_rest.mapper.ClasseMap;
import sn.f.dev.sama_microservice_api_rest.repo.ClasseRepo;
import sn.f.dev.sama_microservice_api_rest.repo.SectorRepo;
import sn.f.dev.sama_microservice_api_rest.service.IClasse;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClasseImpl implements IClasse {

    private final ClasseRepo classeRepository;
    private final SectorRepo sectorRepository;
    private final ClasseMap classeMap;

    @Override
    public String saveClasse(ClasseDto classeDto) {
        Classe classe = classeMap.toEntity(classeDto);
        // Charger le secteur depuis la DB
        classe.setSector(sectorRepository.findById(classeDto.getSectorId())
                .orElseThrow(() -> new RuntimeException("Sector not found")));
        classeRepository.save(classe);
        return "Classe enregistrée avec succès";
    }

    @Override
    public ClasseDto getClasseById(Long idClasse) {
        Classe classe = classeRepository.findById(idClasse)
                .orElseThrow(() -> new RuntimeException("Classe not found"));
        return classeMap.toDto(classe);
    }

    @Override
    public boolean deleteClasseById(Long id) {
        if (classeRepository.existsById(id)) {
            classeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateClasseById(ClasseDto classeDto, Long idClasse) {
        return classeRepository.findById(idClasse).map(existing -> {
            existing.setNameClasse(classeDto.getNameClasse());
            existing.setSector(sectorRepository.findById(classeDto.getSectorId())
                    .orElseThrow(() -> new RuntimeException("Sector not found")));
            classeRepository.save(existing);
            return true;
        }).orElse(false);
    }

    @Override
    public List<ClasseDto> liste() {
        return classeRepository.findAll()
                .stream()
                .map(classeMap::toDto)
                .collect(Collectors.toList());
    }
}
