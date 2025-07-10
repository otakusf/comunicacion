package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.Data;

@Data
public class TipoDocumentoSGP {
    private String idTipoDocumento;
    private String descripcion;
    private String estaActivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
}
