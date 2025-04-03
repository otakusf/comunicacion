package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores;

public class ForbiddenException extends RuntimeException{
    public ForbiddenException(String message){
        super(message);
    }
}
