package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ofert;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(value = "oferta", url = "${msOfertaUrl}")
public interface OfertCom {

    @GetMapping("periodo/buscarPorIdParaUcuencaid/{id}")
    ApiRes getVigentPeriod(@PathVariable("id") int id, @RequestHeader(value = "token")String token);
}