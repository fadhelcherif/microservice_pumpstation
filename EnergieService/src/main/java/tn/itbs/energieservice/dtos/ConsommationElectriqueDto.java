package tn.itbs.energieservice.dtos;


import tn.itbs.energieservice.ConsommationElectrique;

import java.time.LocalDateTime;

public record ConsommationElectriqueDto(Long id, Double puissanceMesuree, LocalDateTime dateMesure, Long pompeId) {

    public static ConsommationElectriqueDto toDto(ConsommationElectrique c) {
        return new ConsommationElectriqueDto(c.getId(), c.getPuissanceMesuree(), c.getDateMesure(), c.getPompe().getId());
    }
}