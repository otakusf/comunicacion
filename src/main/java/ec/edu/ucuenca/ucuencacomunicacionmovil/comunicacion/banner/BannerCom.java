package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.*;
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

    @GetMapping("api/svq-cuenca-x-stac")
    List<CalificacionBanner> getCalificaciones(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );

    @GetMapping("api/svq-cuenca-x-gcom")
    List<TipoComponenteCalificacion> getTipoComponente(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );
    @GetMapping("api/svq-cuenca-x-ifma")
    List<InformacionAcademicaEstudianteBanner> getInformacionAcademica(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );

    @GetMapping("api/svq-cuenca-x-prle")
    List<CarreraBanner> getCarrera(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );

    @GetMapping("api/svq-cuenca-x-stuc")
    List<EstructuraCurricularBanner> getEstructuraCurricular(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );

    @GetMapping("api/svq-cuenca-x-avac")
    List<AvanceAcademicoBanner> getAvanceAcademico(
            @RequestParam("criteria") String criteria,
            @RequestHeader("Authorization") String token,
            @RequestHeader("Accept") String accept,
            @RequestHeader("Content-Type") String contentType
    );
}
