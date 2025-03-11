package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CampBuildingDTO {
    @JsonProperty("cod_edificio")
    private final String codEdificio;
    @JsonProperty("cod_campus")
    private final String codCampus;
    @JsonProperty("ciudad")
    private final String ciudad;
    @JsonProperty("cod_sede")
    private final String codSede;
    @JsonProperty("max_capacidad")
    private final String maxCapacidad;
    @JsonProperty("calle_principal")
    private final String callePrincipal;
}
