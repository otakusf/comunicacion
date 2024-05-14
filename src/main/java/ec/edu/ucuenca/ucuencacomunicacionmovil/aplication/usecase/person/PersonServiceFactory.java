package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase.person;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.PersonService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.impl.PersonServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl.UCuencaIDServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.OkHttpClientConfig;

public class PersonServiceFactory {

    public static PersonService createService(){
        HttpClientService httpClientService = new HttpClientService(new OkHttpClientConfig().okHttpClient()); // Asume configuración adecuada.
        return new PersonServiceImpl( httpClientService);
    }


}
