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
public class AvanceAcademicoBanner {
    @JsonProperty("banner_id")
    private String bannerId;

    @JsonProperty("cod_area")
    private String codArea;

    @JsonProperty("desc_area")
    private String descArea;

    @JsonProperty("cod_programa")
    private String codPrograma;

    @JsonProperty("cod_periodo_efec")
    private String codPeriodoEfec;

    @JsonProperty("cod_nivel")
    private String codNivel;

    @JsonProperty("cod_tipo_asignatura")
    private String codTipoAsignatura;

    @JsonProperty("cod_nrc")
    private String codNrc;

    @JsonProperty("titulo")
    private String titulo;

    @JsonProperty("periodo")
    private String periodo;

    @JsonProperty("cod_asignatura")
    private String codAsignatura;

    @JsonProperty("cod_curso")
    private String codCurso;

    @JsonProperty("nota_final")
    private Double notaFinal;

    @JsonProperty("numero_creditos_horas")
    private Integer numeroCreditosHoras;

    @JsonProperty("cod_tipo_calificacion")
    private String codTipoCalificacion;
}

