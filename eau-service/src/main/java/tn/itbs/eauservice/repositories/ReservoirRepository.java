package tn.itbs.eauservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.eauservice.Reservoir;

public interface ReservoirRepository extends JpaRepository<Reservoir, Long> {
}