package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;
import feign.RequestLine;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;


//@FeignClient(value = "ucuencaID", url = "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/")
public interface UcuencaIDCom {
    @RequestLine("GET ucuencaid/buscar/porIdentificacion/{identificacion}")
    ApiRes obtenerUCuencaIDMasReciente(
            @PathVariable("identificacion") String identificacion,
            @RequestParam(value = "n", required = false) Integer n);
            //@RequestHeader("Header-Name") String headerValue); por si necesitan agregar el token
}
