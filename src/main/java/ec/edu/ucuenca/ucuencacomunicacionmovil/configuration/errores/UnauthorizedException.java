package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}

