package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoComponenteCalificacion {
    @JsonProperty("cod_periodo")
    private String codPeriodo;
    @JsonProperty("cod_nrc")
    private String codNrc;
    @JsonProperty("cod_componente")
    private int codComponente;
    @JsonProperty("short_name")
    private String shortName;
    @JsonProperty("max_nota")
    private int maxNota;
    @JsonProperty("desc_comp")
    private String descComp;
    @JsonProperty("min_nota")
    private int minNota;
    @JsonProperty("cod_escala")
    private String codEscala;
}
