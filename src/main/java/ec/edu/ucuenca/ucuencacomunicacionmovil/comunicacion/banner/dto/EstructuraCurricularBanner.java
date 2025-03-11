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
public class EstructuraCurricularBanner {
    @JsonProperty("cod_programa")
    private String codPrograma;

    @JsonProperty("cod_periodo_efec")
    private String codPeriodoEfec;

    @JsonProperty("cod_area")
    private String codArea;

    @JsonProperty("cod_regla")
    private String codRegla;

    @JsonProperty("cod_materia")
    private String codMateria;

    @JsonProperty("cod_curso")
    private String codCurso;

    @JsonProperty("nombre_asignatura")
    private String nombreAsignatura;
}
