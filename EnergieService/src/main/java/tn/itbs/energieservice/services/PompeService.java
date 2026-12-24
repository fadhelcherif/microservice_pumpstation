package tn.itbs.energieservice.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.repositories.PompeRepository;

@Service
public class PompeService {

    @Autowired
    private PompeRepository pompeRepository;

    public void ajouter(Pompe pompe) {
        pompeRepository.save(pompe);
    }

    public List<Pompe> consulter() {
        return pompeRepository.findAll();
    }
}