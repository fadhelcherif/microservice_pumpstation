package tn.itbs.eauservice.services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import tn.itbs.eauservice.dtos.SurconsommationEvt;

@Service
public class RabbitService {

    @RabbitListener(queues = "surconsommation.queue")
    public void recevoir(SurconsommationEvt evt) {
        System.out.println("Alerte reçue : pompe " + evt.getPompeId() + " consomme " + evt.getPuissanceMesuree() + " au lieu de " + evt.getPuissanceNormale());
    }
}