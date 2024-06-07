package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.persona;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "personas", url = "${msPersona}")
public interface PersonaCom {
    @GetMapping("/buscarPorIdentificacion/{identificacion:.+}")
    ApiRes buscarPorIdentificacion(
            @PathVariable(value = "identificacion") String identificacion,
            @RequestHeader("token") String token
    );
}
