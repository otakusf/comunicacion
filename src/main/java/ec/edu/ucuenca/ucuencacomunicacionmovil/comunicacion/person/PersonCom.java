package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


@FeignClient(value = "personas", url = "${msPersonasUrl}")
public interface PersonCom {

    @GetMapping("persona/buscarIdPersonaIdentificacionAndTipoClase/{identificacion}/{clasePersona}")
    public ApiRes buscarPersonaPorIdentificacionAndClase(@PathVariable("identificacion") String identificacion,
			@PathVariable("clasePersona") String clasePersona, @RequestHeader(value = "token")String token);

    @PostMapping("persona/listarPersonaBasicaDTOPorIdsUcuencaid")
    public ApiRes listarPersonaBasicaDTOPorIds(@RequestBody  List<Long> ids,
            @RequestHeader(value = "token") String token);

    @GetMapping("empleado/buscarIdUnidadDependencia/{idPersona}")
    public ApiRes findIdUnitDependency(@PathVariable("idPersona") Long idPersona,
                                      @RequestHeader(value = "token")String token);


    @GetMapping("empleadoDatosServidor/buscarPorIdEmpleado/{idEmpleado}")
    public ApiRes findEmployeeServerbyId(@PathVariable("idEmpleado") Long idEmployee,
                                       @RequestHeader(value = "token")String token);
}
