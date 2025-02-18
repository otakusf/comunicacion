package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.sra;

import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ec.edu.ucuenca.ms_app_ucuenca.dto.sra.DiaFestivoDTO;

import java.util.List;

@FeignClient(value = "sra", url = "${msAppSra}", configuration = FeingConfig.class)
public interface SraCom {
    @GetMapping("marcaDocente/{identificacion}")
    boolean marcaDocente(@PathVariable String identificacion);
}
