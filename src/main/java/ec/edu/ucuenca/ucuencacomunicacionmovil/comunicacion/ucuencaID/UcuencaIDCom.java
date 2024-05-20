package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(value = "ucuencaID", configuration = FeignClientConfig.class)
public interface UcuencaIDCom {
    @RequestMapping(method = RequestMethod.GET, value = "ucuencaid/buscar/porIdentificacion/{identificacion}")
    ApiRes obtenerUCuencaIDMasReciente(
            @PathVariable("identificacion") String identificacion,
            @RequestParam(value = "n", required = false) Integer n);
            //@RequestHeader("Header-Name") String headerValue); por si necesitan agregar el token
}
