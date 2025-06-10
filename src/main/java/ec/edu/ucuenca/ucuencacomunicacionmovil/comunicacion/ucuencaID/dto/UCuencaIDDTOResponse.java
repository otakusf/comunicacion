package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UCuencaIDDTOResponse {
    private String identification;
    private String ucuencaIDCode;
    private PersonDTOResponse person;
    private List<ValidityDTOReponse> roles;
    private List<AlumniDTOResponse> alumni;
}
