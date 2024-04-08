package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient.impl.ClienteComunicacionSGA;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.UCuencaIDService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import ec.edu.ucuenca.util.enumeration.EstadoErrorEnum;
import ec.edu.ucuenca.util.exception.UCuencaException;
import ec.edu.ucuenca.util.rest.dto.ApiResponse;
import lombok.RequiredArgsConstructor;


import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

@RequiredArgsConstructor
public class UCuencaIDServiceImpl implements UCuencaIDService {

    private static final Logger logger = Logger.getLogger(UCuencaIDServiceImpl.class.getName());
    private final UCuencaIDMapperImpl mapper;
    private final String token;
    @Override
    public UCuencaID obtenerUCuencaIDMasReciente(String identificacion ) {
        try {
            /// Llamar al http Creado
            ClienteComunicacionSGA clienteSGA = new ClienteComunicacionSGA(token);
            Object obj = clienteSGA.llamarServicioGetSinToken("ucuencaid/buscar/porIdentificacion/" + identificacion + "?n=1", NombreServiciosEnum.MS_UCUENCAID.getCode());
            Gson gson = new Gson();
            String json1 = gson.toJson(obj);
            TypeToken<ApiResponse> tokenAR = new TypeToken<ApiResponse>() {
            };
            ApiResponse objApi = gson.fromJson(json1, tokenAR.getType());
            String error;
            if (objApi.getStatus().equals("OK")) {
                Object objeto = objApi.getObjeto();
                // Verificar si el objeto es una instancia de Collection (por ejemplo, List)
                if (objeto instanceof Collection) {
                    Collection<?> coleccion = (Collection<?>) objeto;
                    // Asumimos que quieres trabajar solo con el primer elemento si es una colección
                    if (!coleccion.isEmpty()) {
                        Object primerElemento = coleccion.iterator().next();
                        // Serializar el primer elemento de la colección
                        error = gson.toJson(primerElemento);
                    } else {
                        // Manejar el caso de colección vacía según sea necesario
                        error = "{}";
                    }
                } else {
                    // Si no es una colección, simplemente serializar el objeto
                    error = gson.toJson(objeto);
                }

                TypeToken<ExternalUCuencaID> typeToken = new TypeToken<ExternalUCuencaID>() {};
                ExternalUCuencaID externalUCuencaID = gson.fromJson(error, typeToken.getType());

                /// Se mapped la respuesta
                return this.mapper.mapToUCuencaID(externalUCuencaID);
            }
            else {
                error = "Error: " + this.getClass().getSimpleName() + "." + (new Object() {
                }).getClass().getEnclosingMethod().getName() + ":" + EstadoErrorEnum.EJECUCION.getCode() + " " + objApi.getMessage();
                throw new UCuencaException(error);
            }

        } catch (Exception e) {

            logger.log(Level.SEVERE, "[obtenerUCuencaID] Imposible obtener UCuencaID para " + identificacion, e);
            return null;
        }
    }
}
