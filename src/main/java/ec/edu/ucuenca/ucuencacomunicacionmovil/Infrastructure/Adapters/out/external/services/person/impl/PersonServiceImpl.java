package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.impl;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import ec.edu.ucuenca.ms_app_ucuenca.dto.GasTokenUsuario;
import ec.edu.ucuenca.ms_sga_persona.modelado.dto.EmpleadoUcuencaIDDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient.impl.ClienteComunicacionSGA;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.PersonService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl.UCuencaIDServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.ApiResponse;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.OkHttpClientConfig;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import ec.edu.ucuenca.util.exception.UCuencaException;
import lombok.RequiredArgsConstructor;
import okhttp3.OkHttpClient;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import static ec.edu.ucuenca.util.dategson.BuildGson.logger;


@Service
public class PersonServiceImpl implements PersonService {


    private static final java.util.logging.Logger logger = Logger.getLogger(UCuencaIDServiceImpl.class.getName());
    private final HttpClientService httpClientService;

    public PersonServiceImpl(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }
    @Override
    public JsonArray getRoles(String gasTokenUsuario) {

        return null;


    }

    public int getIdPersona(String gasTokenUsuario) {
        final HttpClientService httpClientService = new HttpClientService(new OkHttpClientConfig().okHttpClient());
        Map<String, String> headers = new HashMap<>();
        headers.put("token", gasTokenUsuario);

        try {
            String response = httpClientService.performGetRequestWithHeaders("alumno/buscarPorIdentificacion/0107100265",NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode(), headers);
            //logger.debug("<INFERNO DEBUG> idPersona response: " + response);
            return parseIdPersona(response);
        } catch (Exception e) {
            //logger.error("[idPersona] Imposible obtener ID de persona: " + gasTokenUsuario.toString() + ": " + e.toString());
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

    @Override
    public List<EmpleadoUcuencaIDDTO> getEmployeeToCreateUCuencaIDMasive() {
        try {
            String  response = httpClientService.performGetRequest("empleado/datosEmpleadoParaUcuencaIDMasivo", NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode());
            Gson gson = new Gson();
            ApiResponse<List<EmpleadoUcuencaIDDTO>> apiResponse = gson.fromJson(response, new TypeToken<ApiResponse<List<EmpleadoUcuencaIDDTO>>>(){}.getType());
            logger.info("entraaa");
            logger.info(apiResponse.getObjeto().toString());
            if (apiResponse != null && apiResponse.getObjeto() != null && !apiResponse.getObjeto().isEmpty()) {
                return apiResponse.getObjeto();
            }
            return Collections.emptyList();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Unable to obtain employee list.");
            return Collections.emptyList();
        }
    }
}
