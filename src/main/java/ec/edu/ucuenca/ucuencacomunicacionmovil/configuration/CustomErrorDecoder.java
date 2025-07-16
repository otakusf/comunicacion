package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.*;
import feign.Response;
import feign.codec.ErrorDecoder;
import jakarta.servlet.UnavailableException;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeoutException;

@Slf4j
public class CustomErrorDecoder implements ErrorDecoder {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Exception decode(String methodKey, Response response) {
        String url = response.request().url();
        String errorMessage = this.getErrorMessage(response);
        this.logError(response);
        return switch (response.status()) {
            case 400 -> new BadRequestException("400 BAD REQUEST: " + errorMessage + " [" + url + "]");
            case 401 -> new UnauthorizedException("401 UNAUTHORIZED: " + errorMessage + " [" + url + "]");
            case 403 -> new ForbiddenException("403 FORBIDDEN: " + errorMessage + " [" + url + "]");
            case 404 -> new NotFoundException("404 NOT FOUND: " + errorMessage + " [" + url + "]");
            case 409 -> new ResourceAlreadyExistsException("409 CONFLICT: " + errorMessage + " [" + url + "]");
            case 500 -> new InternalServerErrorException("500 INTERNAL SERVER ERROR: " + errorMessage + " [" + url + "]");
            case 502 -> new TimeoutException("Bad Gateway: " + url + "/" + getPath(methodKey));
            case 503 -> new UnavailableException("Unavailable Service: " + url + "/" + getPath(methodKey));

            default -> new Exception(response.status() + " ERROR: " + errorMessage + " [" + url + "]");
        };
    }

    private String getErrorMessage(Response response) {
        String errorMessage = "Error desconocido en la comunicación con el microservicio.";
        try {
            if (response.body() != null) {
                JsonNode errorJson = objectMapper.readTree(response.body().asInputStream());
                errorMessage = errorJson.has("message") ? errorJson.get("message").asText() : errorMessage;
            }
        } catch (IOException e) {
            errorMessage = "Error al leer la respuesta del microservicio.";
        }
        return errorMessage;
    }

    private void logError(Response response){
        String body="";
        String url = response.request().url();
        try {
            body = new String(response.body().asInputStream().readAllBytes(), StandardCharsets.UTF_8);
            log.error("Error en Feign Client: {} - {} - {}", response.status(), body, url);
        } catch (IOException e) {
            log.error("Error en Feign Client: {} - {} - {}", response.status(), response.body(), url);
        }
    }
    private String getPath(String s) {
        try {
            URL url = new URL(s);
            return url.getPath();
        } catch (Exception e) {
            return "";
        }
    }

}