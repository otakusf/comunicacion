package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.Data;

@Data
public class ModalidadEmpleoSGP {
    private int idModalidad;
    private String descripcion;
    private String observaciones;
    private String estaactivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
    private String ingresaRol;
}
