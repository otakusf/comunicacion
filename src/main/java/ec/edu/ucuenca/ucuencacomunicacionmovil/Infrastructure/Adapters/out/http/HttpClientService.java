package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.config.ConfiguracionUtil;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

@Component
public class HttpClientService {
    private final OkHttpClient client;
    private final Logger logger = LoggerFactory.getLogger(HttpClientService.class);

    @Autowired
    public HttpClientService(OkHttpClient client) {
        this.client = client;
    }

    public String performGetRequest(String url) throws IOException {

        Request request = new Request.Builder()
                .url(url)
                .build();
        return executeRequest(request);
    }

    public String performGetRequestWithParams(String url, Map<String, String> queryParams) throws IOException {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(url).newBuilder();
        queryParams.forEach(urlBuilder::addQueryParameter);
        Request request = new Request.Builder()
                .url(urlBuilder.build())
                .build();
        return executeRequest(request);
    }
    public String performGetRequestWithHeaders(String servicioRest, String codigoNombreServiciosEnum, Map<String, String> headers) throws IOException {
        String url = createUrlCommunication(servicioRest, codigoNombreServiciosEnum);
        Request.Builder requestBuilder = new Request.Builder().url(url);
        headers.forEach(requestBuilder::addHeader);
        Request request = requestBuilder.build();
        return executeRequest(request);
    }

    public String performPostRequest(String url, String jsonBody) throws IOException {
        RequestBody body = RequestBody.create(MediaType.get("application/json; charset=utf-8"), jsonBody);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();
        return executeRequest(request);
    }

    public String performCustomRequest(Request request) throws IOException {
        return executeRequest(request);
    }

    private String executeRequest(Request request) throws IOException {
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                logger.error("Request failed with status: " + response.code());
                throw new IOException("Unexpected code " + response);
            }
            return response.body().string();
        }
    }

    private String createUrlCommunication(String servicioRest, String codigoNombreServiciosEnum) {
        // Implementa la lógica para crear la URL basada en los parámetros.
        String url = "";
        if(codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_UCUENCAID.getCode())){
            //String urlUcuencaId = ConfiguracionUtil.VAR_IP_UCUENCAID;
            url = ConfiguracionUtil.VAR_IP_UCUENCAID + servicioRest;
            //url = "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        }

        if (codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode())) {
            url = ConfiguracionUtil.VAR_IP_MS_PERSONAS + servicioRest;
        }

        //url = "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        return url;
    }
}
