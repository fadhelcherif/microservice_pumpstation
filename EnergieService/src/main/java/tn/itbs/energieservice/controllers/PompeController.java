package tn.itbs.energieservice.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.services.PompeService;

@RestController
@RequestMapping("/api/pompes")
public class PompeController {

    @Autowired
    private PompeService pompeService;

    @PostMapping
    public ResponseEntity<String> ajouter(@RequestBody Pompe pompe) {
        pompeService.ajouter(pompe);
        return ResponseEntity.ok("Pompe ajoutée");
    }

    @GetMapping
    public List<Pompe> consulter() {
        return pompeService.consulter();
    }
}