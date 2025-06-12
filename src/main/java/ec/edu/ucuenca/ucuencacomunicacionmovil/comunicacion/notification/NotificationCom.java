package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.notification;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;

@FeignClient(name = "notification", url = "${url.notification}", configuration = FeingConfig.class)
public interface NotificationCom {

    @PostMapping("/notification/send-all-users")
    ResponseEntity<?> sendToAllUsers(@RequestBody Map<String, Object> notificationRequestBody,
            @RequestHeader("x-api-key") String token);

    @PostMapping("/notification/send")
    ResponseEntity<?> sendToSpecificUsers(@RequestBody Map<String, Object> notificationRequestBody,
            @RequestHeader("x-api-key") String token);

}
