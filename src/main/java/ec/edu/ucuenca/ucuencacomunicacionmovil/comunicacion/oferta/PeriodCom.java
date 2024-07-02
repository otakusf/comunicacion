package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.oferta;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(value = "oferta", url = "${url.oferta}", configuration = FeingConfig.class)
public interface PeriodCom {

    @GetMapping("periodo/buscarPeriodosVigentesClase/PRE")
    ApiRes getActivePeriods(@RequestHeader(value = "token", defaultValue = "noToken") String token);

    @GetMapping("horario/buscarGrupoDTO3/docente/{idPersona}/periodo/{idPeriodo}")
    ApiRes getTeacherSchedule(@RequestHeader(value = "token", defaultValue = "noToken") String token, @PathVariable("idPersona") String idPersona, @PathVariable("idPeriodo") String idPeriodo);

    @PostMapping("periodo/listarPorIds")
    ApiRes getPeriodByIds(
            @RequestBody List<Long> idsPeriodo,
            @RequestHeader("token") String token
    );
    @GetMapping("ofertaProceso/buscarPorId/{id}")
    ApiRes buscarPorId(
            @PathVariable(value = "id") Long idOfertaProceso,
            @RequestHeader("token") String token
    );

    @PostMapping("horario/buscarPorIdsGrupoDTO3/{id}")
    ApiRes buscarPorIdsGrupoDTO3(
            @RequestBody List<Long> idsGrupo,
            @PathVariable(value = "id") Long idEstructuraCurricular,
            @RequestHeader("token") String token
    );
}

