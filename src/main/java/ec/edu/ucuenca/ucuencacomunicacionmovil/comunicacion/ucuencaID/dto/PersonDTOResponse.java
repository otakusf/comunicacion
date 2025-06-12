package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonDTOResponse {
    private String names;
    private String lastNames;
    private String email;
    private String image;
}
