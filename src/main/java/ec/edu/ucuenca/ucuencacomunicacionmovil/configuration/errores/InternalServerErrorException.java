package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

public class InternalServerErrorException extends RuntimeException {
    public InternalServerErrorException(String message) {
        super(message);
    }
}
