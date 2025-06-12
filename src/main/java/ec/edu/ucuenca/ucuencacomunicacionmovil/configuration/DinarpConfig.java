package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import feign.auth.BasicAuthRequestInterceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Component
public class DinarpConfig {

    @Value("${dinar_usr1:dinarp}")
    private String username;

    @Value("${dinar_passwd1:dinarp}")
    private String password;

    @Bean
    BasicAuthRequestInterceptor basicAuthRequestInterceptor() {
        return new BasicAuthRequestInterceptor(username, password);
    }

}
