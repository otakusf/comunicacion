package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.persona;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;


@FeignClient(value = "personas", url = "${msPersonasUrl}")
public interface PersonCom {

    @GetMapping("individuoPersona/obtenerDatosPersonalesIndividuoPorIdentificacion/{identificacion}")
    public ApiRes getPersonalData(@PathVariable(value = "identificacion") String identification,@RequestHeader(value = "token")String token);

}
