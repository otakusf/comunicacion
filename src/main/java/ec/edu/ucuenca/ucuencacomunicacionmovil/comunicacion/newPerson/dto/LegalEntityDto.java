package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LegalEntityDto {
    private String businessName;
    private Long legalEntityId;
    private String email;
    private String identification;
}
