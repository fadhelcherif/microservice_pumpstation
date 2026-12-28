package tn.itbs.eauservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.eauservice.DecisionDemarrage;

public interface DecisionRepository extends JpaRepository<DecisionDemarrage, Long> {
}