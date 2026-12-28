package tn.itbs.energieservice.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.dtos.PompeDto;
import tn.itbs.energieservice.services.PompeService;

@RestController
@RequestMapping("/api/pompes")
public class PompeController {

    @Autowired
    private PompeService pompeService;

    @PutMapping("/{id}/demarrer")
    public Boolean demarrer(@PathVariable Long id) {
        return pompeService.demarrer(id);
    }
    @PostMapping
    public ResponseEntity<String> ajouter(@RequestBody Pompe pompe) {
        pompeService.ajouter(pompe);
        return ResponseEntity.ok("Pompe ajoutée");
    }

    @GetMapping("/{id}/disponibilite")
    public Boolean verifierDisponibilite(@PathVariable Long id) {
        return pompeService.verifierDisponibilite(id);
    }


    @GetMapping
    public List<PompeDto> consulter() {
        return pompeService.consulter();
    }

    @GetMapping("/{id}")
    public PompeDto consulterParId(@PathVariable Long id) {
        return pompeService.consulterParId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Pompe pompe) {
        pompeService.update(id, pompe);
        return ResponseEntity.ok("Pompe modifiée");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> supprimer(@PathVariable Long id) {
        pompeService.supprimer(id);
        return ResponseEntity.ok("Pompe supprimée");
    }
}