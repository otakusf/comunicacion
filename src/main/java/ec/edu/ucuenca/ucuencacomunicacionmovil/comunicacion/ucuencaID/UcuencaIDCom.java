package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;


@FeignClient(name = "uceuncaID", url = "${library.ucuencaid.url}", configuration = FeingConfig.class)
public interface UcuencaIDCom {
    @GetMapping("ucuencaid/buscar/porIdentificacion/{identificacion}")
    public ApiRes obtenerUCuencaIDMasReciente(
            @PathVariable("identificacion") String identificacion,
            @RequestParam(value = "n", required = false) Integer n);
    //@RequestHeader("Header-Name") String headerValue); por si necesitan agregar el token


    @GetMapping("ucuencaidAdministracion/buscarDatosPersonalesyUCuencaIDPorIdentificacionYRol/{identificacion}/{rol}")
    public ApiRes buscarDatosPersonalesyUCuencaIDPorIdentificacionYRol(
            @PathVariable("identificacion") String identificacion,
            @PathVariable("rol") String rol,
            @RequestHeader("token") String token
    );

}
