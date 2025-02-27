package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.sra;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.sra.dto.MarcasPorRegistrarDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ec.edu.ucuenca.ms_app_ucuenca.dto.sra.DiaFestivoDTO;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(value = "sra", url = "${msAppSra}", configuration = FeingConfig.class)
public interface SraCom {

    @GetMapping("marcaDocente/{identificacion}")
    boolean marcaDocente(@PathVariable String identificacion);

    @GetMapping("/obtenerUsuariosSinMarcar")
    List<String> obtenerUsuariosSinMarcar();

    @PutMapping("/guardarMarcasProvisionales")
    boolean guardarMarcasProvisionales(@RequestBody MarcasPorRegistrarDTO marcaPorRegistrar);

    // ✅ Nuevo método para guardar marcas almacenadas temporalmente
    @PutMapping("/guardarMarcasAlmacenadas")
    boolean guardarMarcasAlmacenadas(@RequestBody List<MarcasPorRegistrarDTO> marcasPorRegistrarDto);
}

