package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.unit;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(value = "unidad",url = "${msUnidadUrl}")
public interface UnitCom {

    @GetMapping("/unidad/buscarFacultadPorIdUnidadSinValidacionFacultad/{idUnit}")
    public ApiRes getDependencyUnit(@PathVariable(value = "idUnit") String idUnit,@RequestHeader(value = "token")String token);
}
