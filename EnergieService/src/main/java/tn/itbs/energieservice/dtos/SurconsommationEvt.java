package tn.itbs.energieservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
    @AllArgsConstructor
    public class SurconsommationEvt {

        private Long pompeId;
        private Double puissanceMesuree;
        private Double puissanceNormale;
    }
