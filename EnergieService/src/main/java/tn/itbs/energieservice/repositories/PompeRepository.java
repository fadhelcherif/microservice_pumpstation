package tn.itbs.energieservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.energieservice.Pompe;

public interface PompeRepository extends JpaRepository<Pompe, Long> {
}