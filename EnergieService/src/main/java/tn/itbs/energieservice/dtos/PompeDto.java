package tn.itbs.energieservice.dtos;

import tn.itbs.energieservice.Pompe;
import tn.itbs.energieservice.StatutPompe;

public record PompeDto(Long id, String nom, Double puissance, StatutPompe statut) {

    public static PompeDto toDto(Pompe pompe) {
        return new PompeDto(pompe.getId(), pompe.getNom(), pompe.getPuissance(), pompe.getStatut());
    }
}