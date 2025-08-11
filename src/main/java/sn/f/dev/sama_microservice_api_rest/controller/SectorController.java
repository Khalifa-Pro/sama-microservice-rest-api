package sn.f.dev.sama_microservice_api_rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.f.dev.sama_microservice_api_rest.dto.SectorDto;
import sn.f.dev.sama_microservice_api_rest.service.ISector;

import java.util.List;

@RestController
@RequestMapping("/sector-api")
@RequiredArgsConstructor
public class SectorController {


    @Qualifier("ISector")
    private final ISector sectorService;

    @PostMapping("/add-sector")
    public ResponseEntity<String> create(@RequestBody SectorDto dto) {
        return ResponseEntity.ok(sectorService.saveSector(dto));
    }

    @GetMapping("/get-sector/{id}")
    public ResponseEntity<SectorDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(sectorService.getSectorById(id));
    }

    @GetMapping("sectors")
    public ResponseEntity<List<SectorDto>> getAll() {
        return ResponseEntity.ok(sectorService.liste());
    }

    @PutMapping("/update-sector/{id}")
    public ResponseEntity<String> update(@RequestBody SectorDto dto, @PathVariable Long id) {
        boolean updated = sectorService.updateSectorById(dto, id);
        return updated ? ResponseEntity.ok("Secteur mis à jour avec succès")
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete-sector/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        boolean deleted = sectorService.deleteSectorById(id);
        return deleted ? ResponseEntity.ok("Secteur supprimé avec succès")
                : ResponseEntity.notFound().build();
    }
}
