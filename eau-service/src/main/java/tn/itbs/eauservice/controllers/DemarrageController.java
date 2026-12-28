package tn.itbs.eauservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.itbs.eauservice.DecisionDemarrage;
import tn.itbs.eauservice.services.DemarrageService;

import java.util.List;

@RestController
@RequestMapping("/api/demarrages")
public class DemarrageController {

    @Autowired
    private DemarrageService demarrageService;

    @PostMapping
    public DecisionDemarrage demarrer(@RequestBody DecisionDemarrage demande) {
        return demarrageService.demarrer(demande.getPompeId(), demande.getReservoirId());
    }

    @GetMapping
    public List<DecisionDemarrage> consulter() {
        return demarrageService.consulter();
    }
}