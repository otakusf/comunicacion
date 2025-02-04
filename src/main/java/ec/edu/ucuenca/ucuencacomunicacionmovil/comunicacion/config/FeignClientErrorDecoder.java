package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.config;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ResourceNotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class FeignClientErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        HttpStatus status = HttpStatus.valueOf(response.status());

        if (status == HttpStatus.NOT_FOUND) {
            // Manejo para 404
            return new ResourceNotFoundException("Resource not found: " + response.request().url());
        } else if (status.is4xxClientError()) {
            // Manejo genérico para otros errores 4xx
            return new ResponseStatusException(status, "Client error occurred: " + response.request().url());
        } else if (status.is5xxServerError()) {
            // Manejo genérico para errores 5xx
            return new ResponseStatusException(status, "Server error occurred: " + response.request().url());
        }

        return new Exception("Unexpected error occurred: " + response.request().url());
    }
}
