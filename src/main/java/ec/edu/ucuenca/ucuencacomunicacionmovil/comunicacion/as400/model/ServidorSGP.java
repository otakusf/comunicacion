package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServidorSGP {
    private DependenciaSGP dependenciaSGP;
    private CargoSGP cargoSGP;
    private String idPersona;
    private TipoServidorSGP tipoServidorSGP;
}
