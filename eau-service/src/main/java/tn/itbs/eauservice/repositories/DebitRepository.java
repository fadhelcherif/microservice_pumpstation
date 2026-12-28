package tn.itbs.eauservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.eauservice.DebitMesure;

import java.util.List;

public interface DebitRepository extends JpaRepository<DebitMesure, Long> {
    List<DebitMesure> findByPompeId(Long pompeId);
}