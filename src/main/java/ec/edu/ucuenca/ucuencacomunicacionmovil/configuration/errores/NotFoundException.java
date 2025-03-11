package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
