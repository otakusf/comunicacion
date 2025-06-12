package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ValidityDTOReponse {
    private String role;
    private boolean status;
    private String position;
    private String dependency;
    private int period;
    private String currentPeriod;
    private String career;
    private String faculty;
}
