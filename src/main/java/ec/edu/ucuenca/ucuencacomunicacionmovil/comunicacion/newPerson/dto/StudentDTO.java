package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StudentDTO {
    private Long studentId;
    private NaturalPersonDTO naturalPerson;
    private Boolean current;
    private String bannerId; // Nullable
    private String institutionalEmail;
    private StudentTypeDTO studentType;
    private Long personSgaId;
}

