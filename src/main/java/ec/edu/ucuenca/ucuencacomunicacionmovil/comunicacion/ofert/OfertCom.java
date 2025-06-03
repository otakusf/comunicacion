package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ofert;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail.ApiRes;

@FeignClient(value = "ofert", url = "${msOfertaUrl}")
public interface OfertCom {

    @GetMapping("periodo/buscarPorIdParaUcuencaid/{id}")
    ApiRes getVigentPeriod(@PathVariable("id") int id, @RequestHeader(value = "token")String token);
}