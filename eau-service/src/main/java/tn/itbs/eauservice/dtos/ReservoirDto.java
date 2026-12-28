package tn.itbs.eauservice.dtos;


import tn.itbs.eauservice.Reservoir;

public record ReservoirDto(Long id, String nom, Double capaciteTotale, Double volumeActuel, String localisation) {

    public static ReservoirDto toDto(Reservoir r) {
        return new ReservoirDto(r.getId(), r.getNom(), r.getCapaciteTotale(), r.getVolumeActuel(), r.getLocalisation());
    }
}