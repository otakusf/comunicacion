package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.notification;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.notification.model.NotificationRequestBody;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;

@FeignClient(name = "notification", url = "${url.notification}", configuration = FeingConfig.class)
public interface NotificationCom {

    @PostMapping("/notification/send-all-users")
    ResponseEntity<?> sendToAllUsers(@RequestBody NotificationRequestBody notificationRequestBody);

    @PostMapping("/notification/send")
    ResponseEntity<?> sendToSpecificUsers(@RequestBody NotificationRequestBody notificationRequestBody);

}
