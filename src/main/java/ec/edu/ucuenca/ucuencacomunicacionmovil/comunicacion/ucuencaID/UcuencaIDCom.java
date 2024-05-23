package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "uceuncaID", configuration = FeignConfig.class)
public interface UcuencaIDCom {
    @GetMapping("ucuencaid/buscar/porIdentificacion/{identificacion}")
    public ApiRes obtenerUCuencaIDMasReciente(
            @PathVariable("identificacion") String identificacion,
            @RequestParam(value = "n", required = false) Integer n);
            //@RequestHeader("Header-Name") String headerValue); por si necesitan agregar el token
}
