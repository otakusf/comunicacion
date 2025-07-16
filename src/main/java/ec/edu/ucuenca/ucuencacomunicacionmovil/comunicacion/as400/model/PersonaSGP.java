package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.Data;

@Data
public class PersonaSGP {
    private String idPersona;
    private String idDocumento;
    private int idUbicacion;
    private String direccion;
    private String numeroDireccion;
    private String correo;
    private String personeria;
    private String estaActivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
    private TipoDocumentoSGP tipoDocumentoSGP;
}
