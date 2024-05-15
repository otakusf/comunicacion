package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.impl;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.AlumniService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;

@Service
public class AlumniServiceImpl implements AlumniService{

    private static final java.util.logging.Logger logger = Logger.getLogger(AlumniServiceImpl.class.getName());
    private final HttpClientService httpClientService;

    public AlumniServiceImpl(HttpClientService httpClientService) {
        this.httpClientService = httpClientService;
    }

    public String buscarAlumniPorCorreoParaApp(String correo) {
    try {
        String response = httpClientService.performGetRequest("datosAlumni/buscarAlumniPorCorreo/" + correo, NombreServiciosEnum.MS_ALUMNI.getCode());
        Gson gson = new Gson();
        JsonObject respuesta = gson.fromJson(response, JsonObject.class).getAsJsonObject("objeto");
        String alumniEncontrado = respuesta.get("identificacion").getAsString();   
        return alumniEncontrado;
    } catch (Exception e) {
        logger.log(Level.SEVERE, "[buscarAlumniPorCorreoParaApp] Imposible obtener identificacion para " + correo, e);
        return null;
    }
}

}
