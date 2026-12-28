package tn.itbs.eauservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.itbs.eauservice.DebitMesure;
import tn.itbs.eauservice.services.DebitService;

import java.util.List;

@RestController
@RequestMapping("/api/debits")
public class DebitController {

    @Autowired
    private DebitService debitService;

    @PostMapping
    public ResponseEntity<String> ajouter(@RequestBody DebitMesure debit) {
        debitService.ajouter(debit);
        return ResponseEntity.ok("Débit ajouté");
    }

    @GetMapping
    public List<DebitMesure> consulter() {
        return debitService.consulter();
    }

    @GetMapping("/pompe/{pompeId}")
    public List<DebitMesure> consulterParPompe(@PathVariable Long pompeId) {
        return debitService.consulterParPompe(pompeId);
    }
}