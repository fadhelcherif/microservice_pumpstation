package tn.itbs.eauservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.itbs.eauservice.Reservoir;
import tn.itbs.eauservice.dtos.ReservoirDto;
import tn.itbs.eauservice.repositories.ReservoirRepository;

import java.util.List;

@Service
public class ReservoirService {


    @Autowired
    private ReservoirRepository reservoirRepository;

    public void ajouter(Reservoir reservoir) {
        verifierVolume(reservoir);
        reservoirRepository.save(reservoir);
    }

    public List<ReservoirDto> consulter() {
        return reservoirRepository.findAll().stream().map(ReservoirDto::toDto).toList();
    }

    public ReservoirDto consulterParId(Long id) {
        return ReservoirDto.toDto(chercher(id));
    }

    public void update(Long id, Reservoir reservoir) {
        verifierVolume(reservoir);
        Reservoir r = chercher(id);
        r.setNom(reservoir.getNom());
        r.setCapaciteTotale(reservoir.getCapaciteTotale());
        r.setVolumeActuel(reservoir.getVolumeActuel());
        r.setLocalisation(reservoir.getLocalisation());
        reservoirRepository.save(r);
    }

    public void supprimer(Long id) {
        reservoirRepository.delete(chercher(id));
    }

    private void verifierVolume(Reservoir r) {
        if (r.getVolumeActuel() > r.getCapaciteTotale()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le volume dépasse la capacité");
        }
    }

    private Reservoir chercher(Long id) {
        return reservoirRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Réservoir introuvable"));
    }
}




