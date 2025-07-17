package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.Data;

@Data
public class DedicacionSGP {
    private int idDedicacion;
    private String descripcion;
    private String observaciones;
    private int numeroHoras;
    private Integer maximoHoras;
    private Integer minimoHorasRequisito;
    private Integer maximoHorasRequisito;
    private String estaActivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
}
