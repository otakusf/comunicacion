package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.oferta;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(value = "oferta", url = "${url.oferta}")
public interface PeriodCom {
    @GetMapping("periodo/buscarPeriodosVigentesClase/PRE")
    ApiRes getActivePeriods(@RequestHeader(value = "token", defaultValue = "noToken") String token);

    @GetMapping("horario/buscarGrupoDTO3/docente/{idPersona}/periodo/{idPeriodo}")
    ApiRes getTeacherSchedule(@RequestHeader(value = "token", defaultValue = "noToken") String token, @PathVariable("idPersona") String idPersona, @PathVariable("idPeriodo") String idPeriodo);
}
