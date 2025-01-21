package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NaturalPersonClassDTO {
    private List<EmployeeTypeDTO> employeeTypes;
    private List<StudentTypeDTO> studentTypes;
}
