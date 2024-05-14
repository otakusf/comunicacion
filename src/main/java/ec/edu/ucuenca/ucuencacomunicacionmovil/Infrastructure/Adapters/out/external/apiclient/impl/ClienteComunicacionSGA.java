package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient.impl;

import com.google.gson.Gson;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.config.ConfiguracionUtil;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.apiclient.ExternalServiceClient;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import ec.edu.ucuenca.util.exception.UCuencaException;
import ec.edu.ucuenca.util.rest.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.json.GsonHttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import static ec.edu.ucuenca.util.dategson.BuildGson.logger;

@RequiredArgsConstructor
public class ClienteComunicacionSGA implements ExternalServiceClient {
    private final String valorToken;

    @Override
    public ApiResponse llamarServicioGET(String servicioRest, String codigoNombreServiciosEnum) throws UCuencaException {
        String url = creaUrlComunicacion(servicioRest, codigoNombreServiciosEnum);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(new GsonHttpMessageConverter());

            HttpHeaders headers = new HttpHeaders();
            headers.add("token", this.valorToken);
            HttpEntity<String> request = new HttpEntity<>(headers);

            System.out.println(url);

            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, request, String.class);

            if (response.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Failed: HTTP error code : " + response.getStatusCode());
            }

            Gson gson = new Gson();
            return gson.fromJson(response.getBody(), ApiResponse.class);
        } catch (Exception e) {
            System.out.println("Requested URL: " + url);
            // Asumiendo que logger ya está definido e inicializado
//            logger.error("ERROR in llamarServicioGET: " + e.getMessage(), e);
            throw new UCuencaException("ERROR in llamarServicioGET: " + e.getMessage(), e);
        }
    }

    public ApiResponse llamarServicioGetSinToken (String servicioRest, String codigoNombreServiciosEnum) throws UCuencaException {
        String url = creaUrlComunicacion(servicioRest, codigoNombreServiciosEnum);
        //String url =  "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(new GsonHttpMessageConverter());

            System.out.println(url);

            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, null, String.class);

            if (response.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Failed: HTTP error code : " + response.getStatusCode());
            }

            Gson gson = new Gson();
            return gson.fromJson(response.getBody(), ApiResponse.class);
        } catch (Exception e) {
            System.out.println("Requested URL: " + url);
            // Asumiendo que logger ya está definido e inicializado
//            logger.error("ERROR in llamarServicioGET: " + e.getMessage(), e);
            throw new UCuencaException("ERROR in llamarServicioGET: " + e.getMessage(), e);
        }
    }


    private String creaUrlComunicacion(String servicioRest, String codigoNombreServiciosEnum) {
        // Implementa la lógica para crear la URL basada en los parámetros.
        String url = "";
        if(codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_UCUENCAID.getCode())){
            //String urlUcuencaId = ConfiguracionUtil.VAR_IP_UCUENCAID;
            //url = ConfiguracionUtil.VAR_IP_UCUENCAID + servicioRest;
            url = "https://cdspruebas.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        }

        if (codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode())) {
            url = ConfiguracionUtil.VAR_IP_MS_PERSONAS + servicioRest;
        }

        //url = "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        return url;
    }


}
