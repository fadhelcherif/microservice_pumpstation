package tn.itbs.eauservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.itbs.eauservice.DecisionDemarrage;
import tn.itbs.eauservice.Reservoir;
import tn.itbs.eauservice.StatutDecision;
import tn.itbs.eauservice.clients.EnergieClient;
import tn.itbs.eauservice.repositories.DecisionRepository;
import tn.itbs.eauservice.repositories.ReservoirRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DemarrageService {

    @Autowired
    private EnergieClient energieClient;

    @Autowired
    private ReservoirRepository reservoirRepository;

    @Autowired
    private DecisionRepository decisionRepository;

    @Autowired
    private CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    @Value("${eau.volume-min}")
    private Double volumeMin;

    public DecisionDemarrage demarrer(Long pompeId, Long reservoirId) {
        Reservoir reservoir = reservoirRepository.findById(reservoirId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Réservoir introuvable"));

        if (reservoir.getVolumeActuel() < volumeMin) {
            return enregistrer(pompeId, reservoirId, StatutDecision.REFUSEE, "Niveau d'eau insuffisant");
        }

        Boolean disponible = demarrerPompe(pompeId);
        if (disponible == null) {
            return enregistrer(pompeId, reservoirId, StatutDecision.REFUSEE, "Service énergie injoignable");
        }
        if (!disponible) {
            return enregistrer(pompeId, reservoirId, StatutDecision.REFUSEE, "Énergie insuffisante");
        }
        return enregistrer(pompeId, reservoirId, StatutDecision.ACCEPTEE, "Eau et énergie suffisantes");
    }

    public List<DecisionDemarrage> consulter() {
        return decisionRepository.findAll();
    }

    private Boolean demarrerPompe(Long pompeId) {
        return circuitBreakerFactory.create("energie").run(
                () -> energieClient.demarrer(pompeId),
                erreur -> null);
    }

    private DecisionDemarrage enregistrer(Long pompeId, Long reservoirId, StatutDecision statut, String raison) {
        DecisionDemarrage d = new DecisionDemarrage();
        d.setPompeId(pompeId);
        d.setReservoirId(reservoirId);
        d.setStatut(statut);
        d.setRaison(raison);
        d.setDateDecision(LocalDateTime.now());
        return decisionRepository.save(d);
    }
}
