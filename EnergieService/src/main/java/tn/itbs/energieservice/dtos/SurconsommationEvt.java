package tn.itbs.energieservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
    @AllArgsConstructor
    public class SurconsommationEvt {

        private String eventId;
        private Integer version;
        private Long pompeId;
        private Double puissanceMesuree;
        private Double puissanceNormale;
    }
