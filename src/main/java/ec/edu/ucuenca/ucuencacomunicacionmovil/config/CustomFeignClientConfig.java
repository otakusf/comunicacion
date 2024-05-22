package ec.edu.ucuenca.ucuencacomunicacionmovil.config;


import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import feign.Client;
import feign.Contract;
import feign.Feign;
import feign.codec.Decoder;
import feign.codec.Encoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClientsConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(FeignClientsConfiguration.class)
public class CustomFeignClientConfig {

    private ApiRes ucuencaIDClient;

    @Autowired
    public CustomFeignClientConfig(
            Decoder decoder, Encoder encoder, Client client, Contract contract
    ){
        this.ucuencaIDClient = Feign.builder()
                .client(client)
                .encoder(encoder)
                .decoder(decoder)
                .contract(contract)
                .target(ApiRes.class, "https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/");
    }
}
