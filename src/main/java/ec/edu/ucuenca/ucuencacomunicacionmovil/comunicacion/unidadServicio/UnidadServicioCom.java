package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.unidadServicio;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "unidadServicio", url="${url.unidad.servicio}", configuration = FeingConfig.class)
public interface UnidadServicioCom {
    @GetMapping("servicio/buscarPorId/{idServicio}")
    ApiRes buscarPorId(
            @PathVariable(value = "idServicio") Long idServicio,
            @RequestHeader("token") String token
    );
}
