package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(value = "gas", url = "${url.gas}", configuration = FeingConfig.class)
public interface GasCom {
    @GetMapping("rol/listarPorIdAplicativo/{idAplicativo}")
    ApiRes listarPorIdAplicativo(@PathVariable("idAplicativo") String idAplicativo);

    @GetMapping("usuario/ldapUid/{correo}")
    ApiRes personIdentification(@PathVariable("correo") String correo);

    @GetMapping("menu/listarArbolPorIdRol/{idRol}")
    ApiRes listarArbolPorIdRol(@PathVariable("idRol") String idRol);
}