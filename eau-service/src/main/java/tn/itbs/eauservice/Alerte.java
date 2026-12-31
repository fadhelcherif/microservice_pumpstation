package tn.itbs.eauservice;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;


@Data
@Entity
public class Alerte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pompe_id")
    private Long pompeId;

    @Column(name = "puissance_mesuree")
    private Double puissanceMesuree;

    @Column(name = "event_id", unique = true)
    private String eventId;

    @Column(name = "date_alerte")
    private LocalDateTime dateAlerte;
}