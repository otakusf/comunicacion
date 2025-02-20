package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.Calificacion;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.ExternalScheduleDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import jakarta.ws.rs.QueryParam;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "Banner", url = "${authBannerUrl}", configuration = FeingConfig.class)
public interface BannerCom {
    @PostMapping("auth")
    String getToken(@RequestHeader("Authorization") String token);

    @GetMapping("api/svq-cuenca-x-stac")
    List<Calificacion> getCalificaciones(
            @QueryParam("criteria") String bannerID,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );

    @GetMapping("svq-cuenca-x-hstu")
    ExternalScheduleDTO[] getScheduleStudent(
            @QueryParam("criteria") String criteria,
            @RequestHeader("Authorization") String bearerToken,
            @RequestHeader("Accept") String accept,
            @RequestHeader("contentTypes") String contentType,
            @RequestHeader("returnedMediaType") String returnedMediaType
            
    );

}
