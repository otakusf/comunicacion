package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CampusDTO {
    @JsonProperty("cod_campus")
    private String codCampus;

    @JsonProperty("desc_campus")
    private String descCampus;
}
