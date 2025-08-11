package sn.f.dev.sama_microservice_api_rest.service;

import org.springframework.stereotype.Service;
import sn.f.dev.sama_microservice_api_rest.dto.ClasseDto;

import java.util.List;

@Service
public interface IClasse {
    public String saveClasse(ClasseDto classeDto);
    public ClasseDto getClasseById(Long idClasse);
    public boolean deleteClasseById(Long id);
    public boolean updateClasseById(ClasseDto classeDto, Long idClasse);
    public List<ClasseDto> liste();
}
