package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient;

import ec.edu.ucuenca.util.exception.UCuencaException;
import ec.edu.ucuenca.util.rest.dto.ApiResponse;

public interface ExternalServiceClient {
    ApiResponse llamarServicioGET(String servicioRest, String codigoNombreServiciosEnum) throws UCuencaException;
}
