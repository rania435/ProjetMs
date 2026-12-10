package exceptionprojectexample.gestionreservation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Candidat {
    private String nom;
    private String prenom;   // adapte aux champs de ton entité Candidat
}