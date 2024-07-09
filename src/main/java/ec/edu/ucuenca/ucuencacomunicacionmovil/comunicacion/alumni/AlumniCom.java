package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni;

import java.util.Map;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;


@FeignClient(value = "alumni", url = "${msAlumniUrl}")
public interface AlumniCom {
    
    @GetMapping("images/{id}")
    public Map<String,String> getImage(@PathVariable("id") String id,
             @RequestHeader(value = "token")String token);

    @GetMapping("datosAlumni/buscarPorIdentificacion/{identification}")
    public ApiRes getDataAlumni(@PathVariable("identification") String identification,
             @RequestHeader(value = "token")String token);

    @GetMapping("datosProfesional/buscarPorDatoAlumni/{idAlumni}")
    public String getProfessionalData(@PathVariable("idAlumni") Long idAlumni,
             @RequestHeader(value = "token")String token);
}
