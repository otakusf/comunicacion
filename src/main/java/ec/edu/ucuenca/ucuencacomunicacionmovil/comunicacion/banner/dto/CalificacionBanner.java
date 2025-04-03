package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CalificacionBanner {

    @JsonProperty("banner_id")
    private String bannerId;

    @JsonProperty("cod_periodo")
    private String codPeriodo;

    @JsonProperty("cod_tip_periodo")
    private String codTipPeriodo;

    @JsonProperty("cod_nivel")
    private String codNivel;

    @JsonProperty("cod_nrc")
    private String codNrc;

    @JsonProperty("cod_materia")
    private String codMateria;

    @JsonProperty("cod_curso")
    private String codCurso;

    @JsonProperty("nombre_asignatura")
    private String nombreAsignatura;

    @JsonProperty("componentes_calificacion")
    private List<ComponenteCalificacionBanner> componentesCalificacion;
}

