package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDataInformation {
    private ServidorSGP servidorSGP;
    private PersonaNaturalSGP personaNaturalSGP;
    private DedicacionSGP dedicacionSGP;
    private CalidadSGP calidadSGP;
    private PersonaSGP personaSGP;
    private String codigoModalidadEmpleo;
    private String codigoEstadoServidor;
    private Integer idUnidadSGA;
    private List<TelefonoPersonaSGP> telefonosPersonaSGP;
}
