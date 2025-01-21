package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public FeignClientErrorDecoder feignErrorDecoder() {
        return new FeignClientErrorDecoder();
    }
}