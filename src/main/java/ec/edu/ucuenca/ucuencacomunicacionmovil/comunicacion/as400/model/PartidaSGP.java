package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.Data;

@Data
public class PartidaSGP {
    private int idPartida;
    private String descripcion;
    private String numero;
    private String estaUtilizada;
    private String observaciones;
    private String dependenciaPartida;
    private String tienePartida;
    private int partidIdPadre;
    private int nivel;
    private String estaActivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
}
