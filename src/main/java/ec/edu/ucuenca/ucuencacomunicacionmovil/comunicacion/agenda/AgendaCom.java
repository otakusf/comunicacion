package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.agenda;

import com.google.gson.JsonArray;
import feign.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "agenda", url = "${url.agenda}")
public interface AgendaCom {
    @GetMapping("v2/publications")
    public Map<String, Object> getPublicationsAgendas(
            @RequestParam(required = false, defaultValue = "50") String size,
            @RequestParam(required = false, defaultValue = "PUBLISHED") String state  ,
            @RequestHeader("Authorization") String token
    );
}
