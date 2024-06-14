package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.persona;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;


@FeignClient(value = "personas", url = "${msPersonasUrl}")
public interface PersonCom {

    @GetMapping("empleado/datosEmpleadoParaUcuencaIDMasivo")
    ApiRes getEmployeeToCreateUCuencaIDMassive();

    @GetMapping("empleado/datosEmpleadoParaCambiarEstadoMasivo")
    ApiRes getEmployeeToUpdateRoleUCuencaIDMassive();

}
