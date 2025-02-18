package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class MicroserviceCommunicationException extends RuntimeException {
    private final HttpStatus status;

    public MicroserviceCommunicationException(String message) {
        super(message);
        this.status = HttpStatus.SERVICE_UNAVAILABLE;
    }

    public MicroserviceCommunicationException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

}
