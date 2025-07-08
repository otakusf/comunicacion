package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuxInfoCourseDTO {

    private String periodo;
    private String programa;

    @JsonProperty("nombre_programa")
    private String nombrePrograma;

    @JsonProperty("codigo_nivel")
    private String codigoNivel;

    private String escuela;
    private String nrc;
    private String estado;

    @JsonProperty("codigo_campus")
    private String codigoCampus;

    private String campus;

    @JsonProperty("nombre_curso")
    private String nombreCurso;
}
