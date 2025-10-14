package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.persona;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.Alumni;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.AlumniUcuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.DegreeDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@FeignClient(value = "personas", url = "${msPersonasUrl}", configuration = FeingConfig.class)
public interface PersonCom {

    @GetMapping("empleado/datosEmpleadoParaUcuencaIDMasivo")
    ApiRes getEmployeeToCreateUCuencaIDMassive();

    @GetMapping("persona/obtenerPersonasSesion")
    ApiRes getPeopleSession(@RequestHeader("token") String token);

    @GetMapping("docente/buscarPorIdentificacion/{identificacion}")
    ApiRes getTeacherByIdentification(@RequestHeader("token") String token, @PathVariable("identificacion") String identification);

    @GetMapping("alumno/buscarPorIdentificacion/{identificacion:.+}")
    ApiRes buscarPorIdentificacion(
            @PathVariable(value = "identificacion") String identificacion,
            @RequestHeader("token") String token
    );

    @GetMapping("persona/obtenerRoles/{identificacion}")
    List<String> getRolesByIdentification(@PathVariable("identificacion") String identification);

    @GetMapping("persona/buscarIdPersonaIdentificacionAndTipoClase/{identificacion}/{clasePersona}")
    public ApiRes buscarPersonaPorIdentificacionAndClase(@PathVariable("identificacion") String identificacion,
                                                         @PathVariable("clasePersona") String clasePersona, @RequestHeader(value = "token")String token);

    @PostMapping("persona/listarPersonaBasicaDTOPorIds")
    public ApiRes listarPersonaBasicaDTOPorIds(@RequestBody List<Long> ids,
                                               @RequestHeader(value = "token") String token);

    @GetMapping("empleado/buscarIdUnidadDependencia/{idPersona}")
    public ApiRes findIdUnitDependency(@PathVariable("idPersona") Long idPersona,
                                       @RequestHeader(value = "token")String token);


    @GetMapping("empleadoDatosServidor/buscarPorIdEmpleado/{idEmpleado}")
    public ApiRes findEmployeeServerbyId(@PathVariable("idEmpleado") Long idEmployee,
                                         @RequestHeader(value = "token")String token);

    @GetMapping("alumni/identification/${identification}")
    Alumni getAlumni(@PathVariable("identification") String identification);

    @GetMapping("degree/identification/${identification}")
    List<DegreeDTO> getDegrees (@PathVariable("identification") String identification);

    @GetMapping("dinarpTitle/{identification}")
    List<AlumniUcuencaID> getDinarpDegrees(@PathVariable("identification") String identification);
}


