package tn.itbs.eauservice.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "energie-service")
public interface EnergieClient {

    @PutMapping("/api/pompes/{id}/demarrer")
    Boolean demarrer(@PathVariable("id") Long id);
}