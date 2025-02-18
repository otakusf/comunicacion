package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RolPersonDTO {
    private List<RolEmployeeTypeDTO> employeeTypes;
    private List<RolStudentTypeDTO> studentTypes;

}
