package tn.itbs.eauservice;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Reservoir {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Column(name = "capacite_totale")
    private Double capaciteTotale;

    @Column(name = "volume_actuel")
    private Double volumeActuel;

    private String localisation;
}
