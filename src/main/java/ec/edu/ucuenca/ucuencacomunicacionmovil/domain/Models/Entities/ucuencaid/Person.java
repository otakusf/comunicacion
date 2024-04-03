package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    Long idPerson;
    private String nombre;
    private String apellido;
}
