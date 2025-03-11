package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CarreraBanner {
    @JsonProperty("cod_programa")
    private String codPrograma;

    @JsonProperty("desc_programa")
    private String descPrograma;

    @JsonProperty("nivel_programa")
    private String nivelPrograma;

    @JsonProperty("cod_facultad")
    private String codFacultad;
}
