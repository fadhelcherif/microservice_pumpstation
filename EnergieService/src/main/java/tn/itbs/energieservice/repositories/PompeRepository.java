package tn.itbs.energieservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.StatutPompe;

import java.util.List;


public interface PompeRepository extends JpaRepository<Pompe, Long> {
    List<Pompe> findByStatut(StatutPompe statut);
}