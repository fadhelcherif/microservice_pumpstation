package tn.itbs.energieservice.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.StatutPompe;
import tn.itbs.energieservice.dtos.PompeDto;
import tn.itbs.energieservice.repositories.PompeRepository;

@Service
public class PompeService {

    @Autowired
    private PompeRepository pompeRepository;
    @Value("${energie.puissance-max}")
    private Double puissanceMax;

    public Boolean demarrer(Long id) {
        if (!verifierDisponibilite(id)) {
            return false;
        }
        Pompe pompe = chercher(id);
        pompe.setStatut(StatutPompe.EN_MARCHE);
        pompeRepository.save(pompe);
        return true;
    }

    public void ajouter(Pompe pompe) {
        pompeRepository.save(pompe);
    }

    public List<PompeDto> consulter() {
        return pompeRepository.findAll().stream().map(PompeDto::toDto).toList();
    }

    public PompeDto consulterParId(Long id) {
        return PompeDto.toDto(chercher(id));
    }

    public void update(Long id, Pompe pompe) {
        Pompe p = chercher(id);
        p.setNom(pompe.getNom());
        p.setPuissance(pompe.getPuissance());
        p.setStatut(pompe.getStatut());
        pompeRepository.save(p);
    }

    public void supprimer(Long id) {
        pompeRepository.delete(chercher(id));
    }

    private Pompe chercher(Long id) {
        return pompeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pompe introuvable"));
    }
    
    public Boolean verifierDisponibilite(Long id) {
        Pompe pompe = chercher(id);
        double total = pompe.getPuissance();
        for (Pompe p : pompeRepository.findByStatut(StatutPompe.EN_MARCHE)) {
            if (!p.getId().equals(id)) {
                total += p.getPuissance();
            }
        }
        return total <= puissanceMax;
    }
}