package tn.itbs.eauservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SurconsommationEvt {


    private String eventId;
    private Integer version;
    private Long pompeId;
    private Double puissanceMesuree;
    private Double puissanceNormale;
}
