package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class Carrera {
    private String facultad;
    private String nombre;

    public String toString(){
        return "Carrera { facultad=" + this.facultad + ", nombre=" + this.nombre + " }";
    }

}
