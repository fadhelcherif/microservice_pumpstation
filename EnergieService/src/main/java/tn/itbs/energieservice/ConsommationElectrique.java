package tn.itbs.energieservice;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ConsommationElectrique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "puissance_mesuree")
    private Double puissanceMesuree;

    @Column(name = "date_mesure")
    private LocalDateTime dateMesure;

    @ManyToOne
    @JoinColumn(name = "pompe_id")
    private Pompe pompe;
}