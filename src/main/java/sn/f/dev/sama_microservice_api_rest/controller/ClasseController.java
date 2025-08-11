package sn.f.dev.sama_microservice_api_rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.f.dev.sama_microservice_api_rest.dto.ClasseDto;
import sn.f.dev.sama_microservice_api_rest.service.IClasse;

import java.util.List;

@RestController
@RequestMapping("/classe-api")
@RequiredArgsConstructor
public class ClasseController {

    @Qualifier("IClasse")
    private final IClasse classeService;

    @PostMapping("/add-classe")
    public ResponseEntity<String> create(@RequestBody ClasseDto dto) {
        return ResponseEntity.ok(classeService.saveClasse(dto));
    }

    @GetMapping("/get-classe/{id}")
    public ResponseEntity<ClasseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(classeService.getClasseById(id));
    }

    @GetMapping("/classes")
    public ResponseEntity<List<ClasseDto>> getAll() {
        return ResponseEntity.ok(classeService.liste());
    }

    @PutMapping("/update-classe/{id}")
    public ResponseEntity<String> update(@RequestBody ClasseDto dto, @PathVariable Long id) {
        boolean updated = classeService.updateClasseById(dto, id);
        return updated ? ResponseEntity.ok("Classe mise à jour avec succès")
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete-classe/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        boolean deleted = classeService.deleteClasseById(id);
        return deleted ? ResponseEntity.ok("Classe supprimée avec succès")
                : ResponseEntity.notFound().build();
    }
}
