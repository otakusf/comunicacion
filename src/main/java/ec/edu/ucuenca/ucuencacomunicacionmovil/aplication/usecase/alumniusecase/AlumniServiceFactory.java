package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase.alumniusecase;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.AlumniService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.impl.AlumniServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.OkHttpClientConfig;

public class AlumniServiceFactory {

    public static AlumniService createService(){
        HttpClientService httpClientService = new HttpClientService(new OkHttpClientConfig().okHttpClient());
        return new AlumniServiceImpl(httpClientService);
    }
}
