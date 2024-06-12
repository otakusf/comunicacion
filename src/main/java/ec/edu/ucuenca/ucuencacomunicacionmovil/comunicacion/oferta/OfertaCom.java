package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.oferta;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(value = "oferta", url = "${msOfertaUrl}")
public interface OfertaCom {

    @GetMapping("periodo/buscarPorIdParaUcuencaid/{id}")
    ApiRes getVigentPeriod(@PathVariable("id") Long id, @RequestHeader(value = "token")String token);
}