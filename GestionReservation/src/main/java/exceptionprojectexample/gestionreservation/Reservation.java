package exceptionprojectexample.gestionreservation;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    private LocalDate startDate;
    private LocalDate endDate;
    private boolean estValide;
    private Long studentId;
}