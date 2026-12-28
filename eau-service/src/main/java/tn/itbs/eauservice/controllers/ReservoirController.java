package tn.itbs.eauservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.itbs.eauservice.Reservoir;
import tn.itbs.eauservice.dtos.ReservoirDto;
import tn.itbs.eauservice.services.ReservoirService;

import java.util.List;

@RestController
@RequestMapping("/api/reservoirs")
public class ReservoirController {

    @Autowired
    private ReservoirService reservoirService;

    @PostMapping
    public ResponseEntity<String> ajouter(@RequestBody Reservoir reservoir) {
        reservoirService.ajouter(reservoir);
        return ResponseEntity.ok("Réservoir ajouté");
    }

    @GetMapping
    public List<ReservoirDto> consulter() {
        return reservoirService.consulter();
    }

    @GetMapping("/{id}")
    public ReservoirDto consulterParId(@PathVariable Long id) {
        return reservoirService.consulterParId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Reservoir reservoir) {
        reservoirService.update(id, reservoir);
        return ResponseEntity.ok("Réservoir modifié");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> supprimer(@PathVariable Long id) {
        reservoirService.supprimer(id);
        return ResponseEntity.ok("Réservoir supprimé");
    }
}