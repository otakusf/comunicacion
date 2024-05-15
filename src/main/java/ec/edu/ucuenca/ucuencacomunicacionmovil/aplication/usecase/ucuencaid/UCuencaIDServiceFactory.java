package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase.ucuencaid;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.UCuencaIDService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl.UCuencaIDServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.OkHttpClientConfig;

/**
 * Factory class for creating instances of UCuencaIDService.
 * This factory encapsulates the creation logic of UCuencaIDServiceImpl and ensures that all necessary dependencies
 * are properly initialized before the service is used.
 *
 * Usage of this factory allows for centralized control over how instances of UCuencaIDService are configured and instantiated,
 * making the service setup reusable and consistent across different parts of the application or different projects.
 *
 * Example Usage:
 * UCuencaIDService service = UCuencaIDServiceFactory.createService();
 *
 */
public class UCuencaIDServiceFactory {
    /**
     * Creates and returns a new instance of UCuencaIDService.
     * This method sets up all required dependencies for UCuencaIDServiceImpl, including a new mapper and HTTP client.
     * The HttpClientService is configured with a default OkHttpClient configuration.
     *
     * @return UCuencaIDService The fully configured instance of UCuencaIDServiceImpl ready for use.
     */
    public static UCuencaIDService createService() {
        UCuencaIDMapperImpl mapper = new UCuencaIDMapperImpl(); // Asume que esto puede ser instanciado directamente.
        HttpClientService httpClientService = new HttpClientService(new OkHttpClientConfig().okHttpClient()); // Asume configuración adecuada.
        return new UCuencaIDServiceImpl(mapper, httpClientService);
    }

}
