package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "BannerAuth", url = "${authBannerUrl}", configuration = FeingConfig.class)
public interface BannerAuthCom {
    @PostMapping("auth")
    String getToken(@RequestHeader("Authorization") String token);
}
