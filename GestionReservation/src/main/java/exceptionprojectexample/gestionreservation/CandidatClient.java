package exceptionprojectexample.gestionreservation;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "candidat-service")
public interface CandidatClient {

    @GetMapping("/candidats/{id}")   // ou /API/candidats/{id}, selon ton test
    Candidat getCandidatById(@PathVariable("id") Long id);
}