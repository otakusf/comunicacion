package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.in.Models.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonDto {
    //@NotBlank(message = "El id de la persona no puede ser nulo or vacio")
    private Long idPerson;

    private String nombre;
    private String apellido;

}
