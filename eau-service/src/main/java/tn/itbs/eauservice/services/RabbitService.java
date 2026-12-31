package tn.itbs.eauservice.services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.itbs.eauservice.Alerte;
import tn.itbs.eauservice.dtos.SurconsommationEvt;
import tn.itbs.eauservice.repositories.AlerteRepository;

import java.time.LocalDateTime;

@Service
public class RabbitService {
    @Autowired
    private AlerteRepository alerteRepository;

    @RabbitListener(queues = "surconsommation.queue")
    public void recevoir(SurconsommationEvt evt) {
        System.out.println("Alerte reçue : pompe " + evt.getPompeId() + " consomme " + evt.getPuissanceMesuree() + " au lieu de " + evt.getPuissanceNormale());
        if (evt.getPuissanceMesuree() > 1000) {
            throw new IllegalArgumentException("Mesure impossible");
        }
        if (alerteRepository.existsByEventId(evt.getEventId())) {
            System.out.println("Alerte deja traitee : " + evt.getEventId());
            return;
        }
        Alerte a = new Alerte();
        a.setPompeId(evt.getPompeId());
        a.setPuissanceMesuree(evt.getPuissanceMesuree());
        a.setEventId(evt.getEventId());
        a.setDateAlerte(LocalDateTime.now());
        alerteRepository.save(a);
    }
}