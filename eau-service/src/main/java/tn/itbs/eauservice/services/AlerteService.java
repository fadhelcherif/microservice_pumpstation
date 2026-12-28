package tn.itbs.eauservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.itbs.eauservice.Alerte;
import tn.itbs.eauservice.repositories.AlerteRepository;

import java.util.List;

@Service
public class AlerteService {

    @Autowired
    private AlerteRepository alerteRepository;

    public List<Alerte> consulter() {
        return alerteRepository.findAll();
    }
}