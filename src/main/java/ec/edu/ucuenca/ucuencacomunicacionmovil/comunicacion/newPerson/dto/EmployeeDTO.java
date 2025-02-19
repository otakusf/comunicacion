package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeDTO {
    private Long employeeId;
    private NaturalPersonDTO naturalPerson;
    private Boolean current;
    private String bannerId;
    private String institutionalEmail;
    private EmployeeTypeDTO employeeType;
    private Long personSgaId;
}
