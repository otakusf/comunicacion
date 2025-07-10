package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServidorSGP {
    // private DependenciaSGP dependenciaSGP;
    // private CargoSGP cargoSGP;
    // private String idPersona;
    // private TipoServidorSGP tipoServidorSGP;
    private String idPersona;
    private String estaActivo;
    private String creado;
    private Date fechaCreacion;
    private String actualizado;
    private Date fechaActualizacion;
    private int numeroHorasSemana;
    private int idTipoRol;
    private int idDedicacion;
    private int sueldoBasico;
    private int idCategoria;
    private String esCaucionado;
    private Date fechaIngreso;
    private String observaciones;
    private Date fechaJubilacion;
    private String esSentencia;
    private DependenciaSGP dependenciaSGP;
    private CargoSGP cargoSGP;
    private CargoSGP cargoDirectivoSGP;
    private ModalidadEmpleoSGP modalidadEmpleoSGP;
    private EstadoServidorSGP estadoServidorSGP;
    private TipoServidorSGP tipoServidorSGP;
    private PartidaSGP partidaSGP;
    private CalidadSGP calidadSGP;
    private Object restriccionHoras; // Could use a proper type if known
    private int claiesId;
}
