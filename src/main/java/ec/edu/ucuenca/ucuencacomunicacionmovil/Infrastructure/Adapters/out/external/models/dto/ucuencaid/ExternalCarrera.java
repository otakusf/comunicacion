package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ExternalCarrera {
    private String facultad;
    private String nombre;

    public String toString(){
        return "Carrera { facultad=" + this.facultad + ", nombre=" + this.nombre + " }";
    }
}
