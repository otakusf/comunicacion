package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.unit;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail.ApiRes;
@FeignClient(value = "unidad",url = "${msUnidadUrl}")
public interface UnitCom {

    @GetMapping("/unidad/buscarFacultadPorIdUnidadSinValidacionFacultad/{idUnit}")
    public ApiRes getDependencyUnit(@PathVariable(value = "idUnit") Long idUnit,@RequestHeader(value = "token")String token);
}
