package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.config.FeignConfig;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        value = "as400",
        url = "${msAs400Url}",
        configuration = FeignConfig.class
)
public interface As400Com {
    @GetMapping("/mostrarDatosServidor/{identificacion}")
    ApiRes getDataServer(
            @PathVariable("identificacion") String identificacion,
            @RequestHeader(value = "token") String token
    );
}
