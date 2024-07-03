package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
