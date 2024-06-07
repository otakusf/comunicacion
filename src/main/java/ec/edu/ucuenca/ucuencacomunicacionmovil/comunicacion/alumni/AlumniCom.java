package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msAlumni", url = "${msAlumni}")
public interface AlumniCom {
    @GetMapping("/datosAlumni/buscarAlumniPorCorreo/{correo}")
    public ApiRes obtenerUcuencaIdAlumniSiExisteCedulaYCorreo(
            @PathVariable("correo") String correo);
    @GetMapping("alumniapp/existeAlumni/{identificacion}/{correo}")
    public boolean existeALumni(
            @PathVariable(value = "identificacion") String identificacion,
            @PathVariable(value = "correo")String correo);
}
