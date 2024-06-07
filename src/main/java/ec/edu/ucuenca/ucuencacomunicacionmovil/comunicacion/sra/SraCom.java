package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.sra;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ec.edu.ucuenca.ms_app_ucuenca.dto.sra.DiaFestivoDTO;

import java.util.List;

@FeignClient(value = "sra", url = "${msAppSra}")
public interface SraCom {
    @GetMapping("/obtenerDiasFestivos/{mes}/{anio}")
    List<DiaFestivoDTO> obtenerDiasFestivos(
            @PathVariable int mes,
            @PathVariable int anio
    );
}
