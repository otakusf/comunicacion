package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.matricula;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@FeignClient(name = "matricula", url = "${url.matricula}", configuration = FeingConfig.class)
public interface MatriculaCom {
    @GetMapping("estructuraCurricularXEstudiante/estadoEstructuraCurricular/unidad/0/estudiante/{idEstudiante}")
    ApiRes sacarIdsEstructurasCursandoPorIdEstudiante(
            @PathVariable("idEstudiante") String idEstudiante,
            @RequestHeader("token") String token
    );
    @GetMapping("registroAcademicoPorDetalleRegistroAcademico/recuperarAvanceEstructuraCurricularConValoresTotales/{idEstructura}/{idEstudiante}")
    ApiRes recuperarAvanceEstructuraCurricularConValoresTotales(
            @PathVariable("idEstructura") Long idEstructura,
            @PathVariable("idEstudiante") Long idEstudiante,
            @RequestHeader("token") String token
    );
    @GetMapping("detalleAporte/registroCalificacion/idPersona/{idEstudiante}/idOferta/{idOferta}/listar")
    ApiRes sacarCalificaciones(
            @PathVariable("idEstudiante") Integer idEstudiante,
            @PathVariable("idOferta") Long idOferta,
            @RequestHeader("token") String token
    );

    @GetMapping("registroPersona/recuperarIdsPeriodosPorIdPersona/{idEstudiante}/MAT")
    ApiRes obtenerPeriodosEstudiante(
            @PathVariable("idEstudiante") Integer idEstudiante,
            @RequestHeader("token") String token
    );

    @PostMapping("registroPersona/periodosConinternado/{idPersona}/estado/{estado}/tipoServicio/{tipoServicio}/periodos")
    ApiRes buscarPorIdPersonaEstadoTipoServicioYPeriodo(
            @PathVariable("idPersona") Long idPersona,
            @PathVariable("estado") String estado,
            @PathVariable("tipoServicio") String tipoServicio,
            @RequestBody List<Long> idPeriodos,
            @RequestHeader("token") String token
    );

    @GetMapping("detalleAporte/registroCalificacion/idPersona/{idPersona}/idOferta/{idOferta}/listar")
    ApiRes listarRegistrosCalificacionesPorPersonaYOferta(
            @PathVariable(value="idPersona") Long idPersona,
            @PathVariable(value="idOferta") Long idOferta,
            @RequestHeader("token") String token
    );

    @GetMapping("registroPersonaAsignatura/recuperarIdsGrupo/estudiante/{idEstudiante}/oferta/{idOferta}")
    ApiRes recuperarIdsGrupoPorEstudianteYOferta(
            @PathVariable(value = "idEstudiante") Long idEstudiante,
            @PathVariable(value = "idOferta") Long idOferta,
            @RequestHeader("token") String token
    );

    @GetMapping("estructuraCurricularXEstudiante/recuperarCarrerasPorUnidadYEstructuraCurricularEstudianteCursando/{idStudent}/0")
    public ApiRes getFacultyCareer(@PathVariable(value = "idStudent") Long idStudent, @RequestHeader(value = "token")String token);
}
