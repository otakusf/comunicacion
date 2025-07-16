package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PersonaNaturalSGP {
    private String id;
    private Integer idUbicacion;
    private String apellidos;
    private String nombres;
    private String lugarNacimiento;
    private LocalDate fechaNacimiento;
    private String genero;
    private String tipoSangre;
    private String estadoCivil;
    private String ruc;
    private String numeroIESS;
    private String libretaMilitar;
    private String emailPersonal;
    private String estaActivo;
    private String creado;
    private LocalDate fechaCreacion;
    private String actualizado;
    private LocalDate fechaActualizacion;
}
