package tn.itbs.energieservice.controllers;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.itbs.energieservice.ConsommationElectrique;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.itbs.energieservice.dtos.ConsommationElectriqueDto;
import tn.itbs.energieservice.services.ConsommationService;

import java.util.List;


@RestController
@RequestMapping("/api/consommations")
public class ConsommationController {

    @Autowired
    private ConsommationService consommationService;

    @PostMapping
    public ResponseEntity<String> ajouter(@RequestBody ConsommationElectrique consommation) {
        if (consommationService.ajouter(consommation)) {
            return ResponseEntity.ok("Surconsommation détectée");
        }
        return ResponseEntity.ok("Consommation ajoutée");
    }

    @GetMapping
    public List<ConsommationElectriqueDto> consulter() {
        return consommationService.consulter();
    }
}