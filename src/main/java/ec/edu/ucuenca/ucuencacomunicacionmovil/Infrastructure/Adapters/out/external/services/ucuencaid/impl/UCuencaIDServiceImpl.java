package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient.impl.ClienteComunicacionSGA;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.UCuencaIDService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import lombok.RequiredArgsConstructor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@RequiredArgsConstructor
public class UCuencaIDServiceImpl implements UCuencaIDService {
    private final String msUCuencaIDURL;
    private final OkHttpClient client;
    private final UCuencaIDMapperImpl mapper;
    private final String token;
    @Override
    public UCuencaID obtenerUCuencaIDMasReciente(String identificacion ) {
        try {
            Request req = new Request.Builder()
                    .url(msUCuencaIDURL + "ucuencaid/buscar/porIdentificacion/" + identificacion + "?n=1")
                    .get()
                    .build();
            /// Llamar al http Creado
            ClienteComunicacionSGA clienteSGA = new ClienteComunicacionSGA(token);
            //Object obj = clienteSGA.llamarServicioGetSinToken("ucuencaid/buscar/porIdentificacion/" + identificacion + "?n=1", NombreServiciosEnum.MS_UCUENCAID.getCode());

            Response response = client.newCall(req).execute();
            String res = response.body().string();
            JsonObject jsonObject = JsonParser.parseString(res).getAsJsonObject();
            Gson gson = new Gson();
            ExternalUCuencaID externalUCuencaID = gson.fromJson(jsonObject.get("objeto").getAsJsonArray().get(0), ExternalUCuencaID.class);
            // Suponiendo que tienes una función para mapear la respuesta
            UCuencaID id = this.mapper.mapToUCuencaID(externalUCuencaID);

            // Aquí deberías llamar a otro servicio de tu dominio/aplicación para manejar este proceso
            // generarYGuardarQRSiNoExiste(id);
            return id;

        } catch (Exception e) {
            // logger.error debería ser manejado adecuadamente según tu framework o configuración
            System.err.println("[obtenerUCuencaID] Imposible obtener UCuencaID para " + identificacion + ": " + e.toString());
            return null;
        }
    }
}
