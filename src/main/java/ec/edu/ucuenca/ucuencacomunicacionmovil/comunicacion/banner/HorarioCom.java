package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.ExternalScheduleDTO;
import feign.Headers;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "horarios", url = "${api.horarios.url}")
@Headers({
        "Accept: application/vnd.hedtech.integration.v1.0.0+json",
        "contentTypes: application/vnd.hedtech.integration.v1.0.0+json",
        "returnedMediaType: application/vnd.hedtech.integration.v1.0.0+json"
})
public interface HorarioCom {
    @GetMapping
    ExternalScheduleDTO[] getScheduleStudent(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String bearerToken
    );
}
