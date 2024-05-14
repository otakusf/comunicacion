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

/**
 * Provides utility methods for performing HTTP requests using OkHttpClient.
 * This component is designed to handle various types of HTTP requests including GET, POST, and requests with custom headers or query parameters.
 *
 * It abstracts the complexity of direct HTTP communication, offering simple methods to perform requests and retrieve responses as strings.
 */
@Component
public class HttpClientService {
    private final OkHttpClient client;
    private final Logger logger = LoggerFactory.getLogger(HttpClientService.class);

    /**
     * Constructs an instance of HttpClientService with a pre-configured OkHttpClient.
     *
     * @param client The OkHttpClient instance to be used for all requests made by this service.
     */
    @Autowired
    public HttpClientService(OkHttpClient client) {
        this.client = client;
    }

    /**
     * Performs a GET request to the specified REST service using an enumerated service code.
     *
     * @param servicioRest The REST endpoint path.
     * @param codigoNombreServiciosEnum The code of the service enum identifying the base URL.
     * @return The response body as a String.
     * @throws IOException If the request fails or the response cannot be successfully parsed.
     */
    public String performGetRequest(String servicioRest, String codigoNombreServiciosEnum) throws IOException {
        String url = createUrlCommunication(servicioRest, codigoNombreServiciosEnum);
        Request request = new Request.Builder()
                .url(url)
                .build();
        return executeRequest(request);
    }

    /**
     * Performs a GET request with additional query parameters.
     *
     * @param url The base URL to which the request is made.
     * @param queryParams A map of query parameter names and values to be included in the request URL.
     * @return The response body as a String.
     * @throws IOException If the request fails or the response cannot be successfully parsed.
     */
    public String performGetRequestWithParams(String url, Map<String, String> queryParams) throws IOException {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(url).newBuilder();
        queryParams.forEach(urlBuilder::addQueryParameter);
        Request request = new Request.Builder()
                .url(urlBuilder.build())
                .build();
        return executeRequest(request);
    }
    /**
     * Performs a GET request with custom headers.
     *
     * @param servicioRest The REST endpoint path.
     * @param codigoNombreServiciosEnum The service code enum for the base URL.
     * @param headers A map of header fields and values to be included in the request, this case is used when the micro has a token.
     * @return The response body as a String.
     * @throws IOException If the request fails or the response cannot be successfully parsed.
     */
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


    /**
     * Executes an HTTP request and returns the response body as a string.
     *
     * @param request The Request object representing the HTTP request.
     * @return The response body as a String if the response is successful.
     * @throws IOException If the request fails or the response status code indicates an error.
     */
    private String executeRequest(Request request) throws IOException {
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                logger.error("Request failed with status: " + response.code());
                throw new IOException("Unexpected code " + response);
            }
            return response.body().string();
        }
    }

    /**
     * Constructs a URL for communication based on the service REST path and a service code enum.
     *
     * @param servicioRest The REST endpoint path.
     * @param codigoNombreServiciosEnum The service code enum that helps determine the base URL.
     * @return The fully constructed URL as a String.
     */
    private String createUrlCommunication(String servicioRest, String codigoNombreServiciosEnum) {

        String url = "";
        if(codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_UCUENCAID.getCode())){
            //String urlUcuencaId = ConfiguracionUtil.VAR_IP_UCUENCAID;
            url = ConfiguracionUtil.VAR_IP_UCUENCAID + servicioRest;
            //url = "https://cdspruebas.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        }

        if (codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode())) {
            url = ConfiguracionUtil.VAR_IP_MS_PERSONAS + servicioRest;
        }


        if (codigoNombreServiciosEnum.equals(NombreServiciosEnum.MS_CONFIGURACION_PERSONAS.getCode())) {
            url = ConfiguracionUtil.VAR_IP_MS_PERSONAS + servicioRest;
        }


        //url = "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/" + servicioRest;
        return url;
    }
}
