package tn.itbs.eauservice;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class DebitMesure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pompe_id")
    private Long pompeId;

    private Double debit;

    private String unite;

    @Column(name = "date_mesure")
    private LocalDateTime dateMesure;
}