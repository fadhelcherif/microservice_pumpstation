package tn.itbs.eauservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.eauservice.Alerte;

public interface AlerteRepository extends JpaRepository<Alerte, Long> {
    boolean existsByEventId(String eventId);
}