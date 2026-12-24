package tn.itbs.energieservice;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Pompe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private Double puissance;

    @Enumerated(EnumType.STRING)
    private StatutPompe statut;
}