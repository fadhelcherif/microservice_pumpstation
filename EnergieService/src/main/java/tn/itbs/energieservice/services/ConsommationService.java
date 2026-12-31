package tn.itbs.energieservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.itbs.energieservice.ConsommationElectrique;
import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.dtos.ConsommationElectriqueDto;
import tn.itbs.energieservice.dtos.SurconsommationEvt;
import tn.itbs.energieservice.repositories.ConsommationRepository;
import tn.itbs.energieservice.repositories.PompeRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import java.util.UUID;

@Service
public class ConsommationService {

    @Autowired
    private ConsommationRepository consommationRepository;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private PompeRepository pompeRepository;

    public Boolean ajouter(ConsommationElectrique consommation) {
        Pompe pompe = pompeRepository.findById(consommation.getPompe().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pompe introuvable"));
        consommation.setPompe(pompe);
        consommation.setDateMesure(LocalDateTime.now());
        consommationRepository.save(consommation);
        if (consommation.getPuissanceMesuree() > pompe.getPuissance()) {
            SurconsommationEvt evt = new SurconsommationEvt(UUID.randomUUID().toString(), 1, pompe.getId(), consommation.getPuissanceMesuree(), pompe.getPuissance());            rabbitTemplate.convertAndSend("pompage.exchange", "surconsommation.key", evt);
            return true;
        }
        return false;    }

    public List<ConsommationElectriqueDto> consulter() {
        return consommationRepository.findAll().stream().map(ConsommationElectriqueDto::toDto).toList();
    }
}