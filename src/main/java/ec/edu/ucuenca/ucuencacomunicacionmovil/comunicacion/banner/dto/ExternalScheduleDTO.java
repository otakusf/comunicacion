package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExternalScheduleDTO {
    @JsonProperty("banner_id_est")
    private String studentId;

    @JsonProperty("cod_periodo")
    private String period;

    @JsonProperty("fech_ini_clas")
    private String fechaInicio;

    @JsonProperty("fech_fin_clas")
    private String fechaFin;

    @JsonProperty("cod_program")
    private String codProgram ;

    @JsonProperty("cod_tip_periodo")
    private String tipoPeriodo;

    @JsonProperty("desc_tip_periodo")
    private String descTipoPeriodo;

    @JsonProperty("cod_nivel")
    private String level;

    @JsonProperty("cod_materia")
    private String subjectCode;

    @JsonProperty("cod_curso")
    private String codigoCurso;

    @JsonProperty("cod_nrc")
    private String codNrc;

    @JsonProperty("cod_comp_aprend")
    private String learningComponent;

    @JsonProperty("comp_aprend_desc")
    private String learningComponentDescription;

    @JsonProperty("grup_subgrup")
    private String group;

    @JsonProperty("nombre_asignatura")
    private String subjectName;

    @JsonProperty("banner_id_doc")
    private String teacherId;

    @JsonProperty("apellidos_docente")
    private String teacherLastNames;

    @JsonProperty("nombres_docente")
    private String teacherNames;

    @JsonProperty("cod_salon")
    private String classroom;

    @JsonProperty("cod_edificio")
    private String building;

    @JsonProperty("cod_campus")
    private String campus;

    @JsonProperty("hora_inicio")
    private String startTime;

    @JsonProperty("hora_fin")
    private String endTime;

    @JsonProperty("cod_modalidad")
    private String modality;

    @JsonProperty("cod_tip_matri")
    private String enrollmentType;

    @JsonProperty("categoria")
    private String categoria;

    @JsonProperty("cod_tip_class")
    private String tipoClase;

    @JsonProperty("lunes")
    private String monday;

    @JsonProperty("martes")
    private String tuesday;

    @JsonProperty("miercoles")
    private String wednesday;

    @JsonProperty("jueves")
    private String thursday;

    @JsonProperty("viernes")
    private String friday;

    @JsonProperty("sabado")
    private String saturday;

    @JsonProperty("domingo")
    private String sunday;
}
