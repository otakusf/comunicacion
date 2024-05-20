package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import feign.RequestInterceptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignClientConfig {
    @Bean
    public RequestInterceptor dynamicUrlInterceptor() {
        String filePath = "/home/dtic/Documentos/config.txt";
        return new DynamicUrlInterceptor(() -> UrlSupplier.getUrlFromFile(filePath));
    }
}
