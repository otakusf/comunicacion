package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.Calificacion;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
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

    @GetMapping("svq-cuenca-x-stac")
    List<Calificacion> getCalificaciones(
            @RequestParam("criteria") String bannerID,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("contentTypes") String contentType,
            @RequestHeader("returnedMediaType") String returnedMediaType
    );
}
