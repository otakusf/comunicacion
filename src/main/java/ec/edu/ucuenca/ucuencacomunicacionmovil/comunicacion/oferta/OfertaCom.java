package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.oferta;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

public interface OfertaCom {
    @GetMapping("periodo/buscarPeriodosVigentesClase/PRE")
    ApiRes getActivePeriods(@RequestHeader(value = "token", defaultValue = "noToken") String token);

}
