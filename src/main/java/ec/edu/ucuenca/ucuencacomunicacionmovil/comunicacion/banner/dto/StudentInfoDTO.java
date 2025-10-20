package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class StudentInfoDTO {

    @JsonProperty("banner_id")
    private String bannerId;

    @JsonProperty("cod_tip_doc")
    private String codTipDoc;

    @JsonProperty("ci_desc")
    private String ciDesc;

    @JsonProperty("primer_nombre")
    private String primerNombre;

    @JsonProperty("segundo_nombre")
    private String segundoNombre;

    @JsonProperty("apellido")
    private String apellido;

    @JsonProperty("correo")
    private String correo;

    @JsonProperty("fecha_nacimiento")
    private String fechaNacimiento;

    @JsonProperty("nacionalidad")
    private String nacionalidad;

    @JsonProperty("cod_sex")
    private String codSex;

    @JsonProperty("cod_etnia")
    private String codEtnia;

    @JsonProperty("cod_pais_nacimiento")
    private String codPaisNacimiento;

    @JsonProperty("cod_pais_residencia")
    private String codPaisResidencia;

    @JsonProperty("cod_provincia_residencia")
    private String codProvinciaResidencia;

    @JsonProperty("cod_canton_residencia")
    private String codCantonResidencia;

    @JsonProperty("cod_tip_tele")
    private String codTipTele;

    @JsonProperty("num_tele")
    private String numTele;

    @JsonProperty("rol")
    private String rol;

    @JsonProperty("programas_estudiante")
    private List<ProgramaEstudiante> programasEstudiante;

    @Data
    public static class ProgramaEstudiante {

        @JsonProperty("cod_periodo")
        private String codPeriodo;

        @JsonProperty("cod_programa")
        private String codPrograma;

        @JsonProperty("cod_facultad")
        private String codFacultad;

        @JsonProperty("desc_facultad")
        private String descFacultad;

        @JsonProperty("cod_periodo_efec")
        private String codPeriodoEfec;

        @JsonProperty("desc_malla")
        private String descMalla;
    }
}
