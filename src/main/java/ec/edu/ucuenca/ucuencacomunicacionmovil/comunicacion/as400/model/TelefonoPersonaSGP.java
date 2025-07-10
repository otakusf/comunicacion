package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.Data;

@Data
public class TelefonoPersonaSGP {
    private int idTelefonoPersona;
    private String idPersona;
    private String idTipoTelefono;
    private String numeroTelefono;
    private String estaActivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
}
