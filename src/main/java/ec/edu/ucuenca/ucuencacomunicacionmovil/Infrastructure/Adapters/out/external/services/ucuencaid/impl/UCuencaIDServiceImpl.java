package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@RequiredArgsConstructor
public class UCuencaIDServiceImpl implements UCuencaIDService {

    private final UCuencaIDMapperImpl mapper;
    private final String token;
    @Override
    public UCuencaID obtenerUCuencaIDMasReciente(String identificacion ) {
        try {
           /* Request req = new Request.Builder()
                    .url(msUCuencaIDURL + "ucuencaid/buscar/porIdentificacion/" + identificacion + "?n=1")
                    .get()
                    .build();*/
            /// Llamar al http Creado
            ClienteComunicacionSGA clienteSGA = new ClienteComunicacionSGA(token);
            Object obj = clienteSGA.llamarServicioGetSinToken("ucuencaid/buscar/porIdentificacion/" + identificacion + "?n=1", NombreServiciosEnum.MS_UCUENCAID.getCode());
            Gson gson = new Gson();
            String json1 = gson.toJson(obj);
            TypeToken<ApiResponse> tokenAR = new TypeToken<ApiResponse>() {
            };
            ApiResponse objApi = (ApiResponse)gson.fromJson(json1, tokenAR.getType());
            String error;
            if (objApi.getStatus().equals("OK")) {
                error = gson.toJson(objApi.getObjeto());
                TypeToken<ExternalUCuencaID> token = new TypeToken<ExternalUCuencaID>() {
                };
                ExternalUCuencaID externalUCuencaID = gson.fromJson(error, token.getType());
                // Suponiendo que tienes una función para mapear la respuesta
                UCuencaID id = this.mapper.mapToUCuencaID(externalUCuencaID);
                return id;
            } else {
                error = "Error: " + this.getClass().getSimpleName() + "." + (new Object() {
                }).getClass().getEnclosingMethod().getName() + ":" + EstadoErrorEnum.EJECUCION.getCode() + " " + objApi.getMessage();
                throw new UCuencaException(error);
            }
            //Response response = client.newCall(req).execute();
            //String res = response.body().string();
            //JsonObject jsonObject = JsonParser.parseString(res).getAsJsonObject();
            //Gson gson = new Gson();



            // Aquí deberías llamar a otro servicio de tu dominio/aplicación para manejar este proceso
            // generarYGuardarQRSiNoExiste(id);

        } catch (Exception e) {
            // logger.error debería ser manejado adecuadamente según tu framework o configuración
            System.err.println("[obtenerUCuencaID] Imposible obtener UCuencaID para " + identificacion + ": " + e.toString());
            return null;
        }
    }
}
