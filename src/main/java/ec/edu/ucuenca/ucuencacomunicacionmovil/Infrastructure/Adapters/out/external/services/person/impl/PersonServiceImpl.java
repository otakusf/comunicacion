package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.impl;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import ec.edu.ucuenca.ms_app_ucuenca.dto.GasTokenUsuario;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient.impl.ClienteComunicacionSGA;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.PersonService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.OkHttpClientConfig;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import ec.edu.ucuenca.util.exception.UCuencaException;
import ec.edu.ucuenca.util.rest.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

import static ec.edu.ucuenca.util.dategson.BuildGson.logger;

@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    @Override
    public JsonArray getRoles(String gasTokenUsuario) {

        try {
            ClienteComunicacionSGA clienteSGA = new ClienteComunicacionSGA(gasTokenUsuario);
            Object obj = clienteSGA.llamarServicioGET("persona/obtenerPersonasSession", NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode());
            Gson gson = new Gson();
            String json1 = gson.toJson(obj);
            TypeToken<ApiResponse> tokenAR = new TypeToken<ApiResponse>() {
            };
            ApiResponse objApi = gson.fromJson(json1, tokenAR.getType());
            String error;
            if (objApi.getStatus().equals("OK")) {
                Object objeto = objApi.getObjeto();
                if(objeto instanceof Collection){
                    Collection<?> coleccion = (Collection<?>) objeto;
                    if (!coleccion.isEmpty()) {
                        Object primerElemento = coleccion.iterator().next();
                        error = gson.toJson(primerElemento);
                    } else {
                        error = "{}";
                    }
                } else {
                    error = gson.toJson(objeto);
                }

                TypeToken< ExternalUCuencaID> typeToken = new TypeToken< ExternalUCuencaID>() {};



            } else {
                error = "{}";
            }
            return (JsonArray) objApi.getObjeto();
        } catch (UCuencaException e){
            throw new RuntimeException(e);
        }


    }



    public int getIdPersona(String gasTokenUsuario) {
        final HttpClientService httpClientService = new HttpClientService(new OkHttpClientConfig().okHttpClient());
        Map<String, String> headers = new HashMap<>();
        headers.put("token", gasTokenUsuario);

        try {
            String response = httpClientService.performGetRequestWithHeaders("alumno/buscarPorIdentificacion/0107100265",NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode(), headers);
            logger.debug("<INFERNO DEBUG> idPersona response: " + response);
            return parseIdPersona(response);
        } catch (Exception e) {
            logger.error("[idPersona] Imposible obtener ID de persona: " + gasTokenUsuario.toString() + ": " + e.toString());
            throw new RuntimeException(e);
        }
    }

    private int parseIdPersona(String jsonResponse) throws Exception {
        JsonParser parser = new JsonParser();
        JsonObject jsonObject = parser.parse(jsonResponse).getAsJsonObject();
        JsonObject objeto = jsonObject.getAsJsonObject("objeto");
        if (objeto == null || !objeto.has("idPersona")) {
            throw new Exception("ID de persona no encontrado en la respuesta");
        }
        return objeto.get("idPersona").getAsInt();
    }


}
