package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MallaDTO {
    @JsonProperty("banner_id")
    private String bannerId;

    @JsonProperty("cod_programa")
    private String codPrograma;

    @JsonProperty("cod_per_efec")
    private String codPerEfec;

    @JsonProperty("cod_nivel_programa")
    private String codNivelPrograma;

    @JsonProperty("abreviatura_carrera")
    private String abreviaturaCarrera;

    @JsonProperty("cod_facultad")
    private String codFacultad;

    @JsonProperty("lugar_estudios")
    private String lugarEstudios;

    @JsonProperty("id_malla_curricular")
    private String idMallaCurricular;

    @JsonProperty("desc_malla")
    private String descMalla;

    @JsonProperty("periodo_inicio_estudios")
    private String periodoInicioEstudios;

    @JsonProperty("periodo_culminacion_estudios")
    private String periodoCulminacionEstudios;

    @JsonProperty("num_mat_t")
    private Integer numMatT;

    @JsonProperty("sum_cred_hora_t")
    private Integer sumCredHoraT;
}

