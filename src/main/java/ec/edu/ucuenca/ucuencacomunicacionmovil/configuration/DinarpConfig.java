package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import feign.auth.BasicAuthRequestInterceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DinarpConfig {

    @Value("${dinar_usr}")
    private String username;

    @Value("${dinar_passwd}")
    private String password;

    @Bean
    BasicAuthRequestInterceptor basicAuthRequestInterceptor() {
        System.out.println("usr " + username);
        System.out.println("usr " + password);
        return new BasicAuthRequestInterceptor(username, password);
    }

}
