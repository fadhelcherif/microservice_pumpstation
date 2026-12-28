package tn.itbs.eauservice;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class DecisionDemarrage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pompe_id")
    private Long pompeId;

    @Column(name = "reservoir_id")
    private Long reservoirId;

    @Enumerated(EnumType.STRING)
    private StatutDecision statut;

    private String raison;

    @Column(name = "date_decision")
    private LocalDateTime dateDecision;
}