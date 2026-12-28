package tn.itbs.eauservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.itbs.eauservice.DebitMesure;
import tn.itbs.eauservice.repositories.DebitRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DebitService {

    @Autowired
    private DebitRepository debitRepository;

    public void ajouter(DebitMesure debit) {
        debit.setDateMesure(LocalDateTime.now());
        debitRepository.save(debit);
    }

    public List<DebitMesure> consulter() {
        return debitRepository.findAll();
    }

    public List<DebitMesure> consulterParPompe(Long pompeId) {
        return debitRepository.findByPompeId(pompeId);
    }
}