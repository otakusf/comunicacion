package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.persona;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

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
}


