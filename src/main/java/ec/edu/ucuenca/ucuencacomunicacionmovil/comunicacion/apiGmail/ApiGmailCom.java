package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "correoClient", url = "${msApiGmailUrl}")
public interface ApiGmailCom {

    @PostMapping("/enviarCorreo")
    ResponseEntity<String> enviarCorreo(@RequestBody DatosRequest datosRequest);

    @PostMapping("/enviarCorreo")
    ResponseEntity<String> enviarCorreo(@RequestBody EmailRequestDto datosRequest);

    @PostMapping("/enviarCorreo")
    ResponseEntity<String> enviarCorreo(@RequestBody EmailRequestFilesDto datosRequest);
}
