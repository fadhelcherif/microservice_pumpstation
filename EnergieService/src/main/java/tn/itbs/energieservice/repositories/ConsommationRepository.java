package tn.itbs.energieservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.energieservice.ConsommationElectrique;

public interface ConsommationRepository extends JpaRepository<ConsommationElectrique, Long> {
}
