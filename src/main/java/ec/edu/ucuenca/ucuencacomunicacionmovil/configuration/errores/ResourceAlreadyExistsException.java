package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

public class ResourceAlreadyExistsException extends RuntimeException {
    public ResourceAlreadyExistsException(String message) {
        super(message);
    }
}