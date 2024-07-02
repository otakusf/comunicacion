package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.BadRequestException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.ForbiddenException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.InternalServerErrorException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.errores.NotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        return switch (response.status()) {
            case 400 -> new BadRequestException("Bad Request: "+s);
            case 404 -> new NotFoundException("Not Found: "+s);
            case 500 -> new InternalServerErrorException("Internal Server Error: " + s);
            case 403 -> new ForbiddenException("Token necesario o invalido: "+s);
            default -> new Exception("Generic error: "+s);
        };
    }
}
