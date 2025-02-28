package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherScheduleDTO {
    // Identificación del docente
    @JsonProperty("banner_id")
    private String teacherId;

    // Información del periodo
    @JsonProperty("cod_periodo")
    private String codPeriodo;

    @JsonProperty("fech_ini_clas")
    private String fechIniClase;

    @JsonProperty("fech_fin_clas")
    private String fechFinClase;

    @JsonProperty("cod_tip_periodo")
    private String codTipPeriodo;

    // Información de la asignatura

    @JsonProperty("cod_nrc")
    private String nrc;

    @JsonProperty("cod_materia")
    private String codMateria;

    @JsonProperty("cod_curso")
    private String codCurso;

    @JsonProperty("nombre_asignatura")
    private String nomMateria;

    @JsonProperty("cod_comp_aprend")
    private String nivel;
    private String grupo;
    private String tipoComponente;

    // Atributos específicos de la clase
    @JsonProperty("cod_modalidad")
    private String codModalidad;

    @JsonProperty("categoria")
    private String categoria;

    @JsonProperty("tipo_clase")
    private String tipoClase;

    // Información de sesión y horario
    private String codDia;

    @JsonProperty("hora_inicio")
    private String horaInicio;

    @JsonProperty("hora_fin")
    private String horaFin;

    // Información de ubicación
    @JsonProperty("cod_campus")
    private String codCampus;
    private String codEdificio;
    private String codAula;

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