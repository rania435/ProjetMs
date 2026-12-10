package exceptionprojectexample.gestionreservation;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final CandidatClient candidatClient;
    private final ReservationRepository repo;

    @PostMapping
    public Reservation create(@RequestParam Long studentId,
                              @RequestParam String startDate,
                              @RequestParam String endDate) {
        try {
            candidatClient.getCandidatById(studentId);
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Candidat " + studentId + " introuvable");
        }
        Reservation r = new Reservation();
        r.setStudentId(studentId);
        r.setStartDate(LocalDate.parse(startDate));
        r.setEndDate(LocalDate.parse(endDate));
        r.setEstValide(true);
        return repo.save(r);
    }
    @GetMapping
    public List<Reservation> findAll() {
        return repo.findAll();
    }
}