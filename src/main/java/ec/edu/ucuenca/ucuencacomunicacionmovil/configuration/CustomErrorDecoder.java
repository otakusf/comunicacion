package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.BadRequestException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.ForbiddenException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.InternalServerErrorException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.NotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;
import java.io.IOException;

public class CustomErrorDecoder implements ErrorDecoder {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Exception decode(String methodKey, Response response) {
        String errorMessage = "Error desconocido en la comunicación con el microservicio.";
        String url = response.request().url();

        try {
            if (response.body() != null) {
                JsonNode errorJson = objectMapper.readTree(response.body().asInputStream());
                errorMessage = errorJson.has("message") ? errorJson.get("message").asText() : errorMessage;
            }
        } catch (IOException e) {
            errorMessage = "Error al leer la respuesta del microservicio.";
        }

        return switch (response.status()) {
            case 400 -> new BadRequestException("400 BAD REQUEST: " + errorMessage + " [" + url + "]");
            case 404 -> new NotFoundException("404 NOT FOUND: " + errorMessage + " [" + url + "]");
            case 500 -> new InternalServerErrorException("500 INTERNAL SERVER ERROR: " + errorMessage + " [" + url + "]");
            case 403 -> new ForbiddenException("403 FORBIDDEN: " + errorMessage + " [" + url + "]");
            default -> new Exception(response.status() + " ERROR: " + errorMessage + " [" + url + "]");
        };
    }
}



