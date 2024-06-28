package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(value = "alumni", url = "${msAlumniUrl}")
public interface AlumniCom {
    
    @GetMapping("images/{id}")
    public ResponseEntity<Map<String, String>> getImage(@PathVariable("id") String id);   

}
