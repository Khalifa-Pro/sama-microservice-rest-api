package sn.f.dev.sama_microservice_api_rest.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.f.dev.sama_microservice_api_rest.entity.Sector;

public interface SectorRepo extends JpaRepository<Sector, Long> {
}
