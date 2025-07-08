package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import feign.Request;
import feign.RequestInterceptor;

@Configuration
@Component
public class BannerConfig {

    @Value("${nova.registrationUser:UCu3nC4}")
    private String regUsername;

    @Value("${nova.resgistrationPasswd:4ll0w4cc3ss}")
    private String regPassword;

    @Value("${nova.activeCRNUser:admin}")
    private String actUsername;

    @Value("${nova.activeCRNPasswd:admin}")
    private String actPassword;

    @Bean
    RequestInterceptor dynamicAuthInterceptor() {
        return requestTemplate -> {
            String url = requestTemplate.url(); // Only contains the path, NOT full URL

            if (url.contains("api")) {
                return;
            }

            String username = null;
            String password = null;

            if (url.contains("SZWSCEDU")) {
                username = actUsername;
                password = actPassword;
            } else if (url.contains("SZWSLBHD")) {
                username = regUsername;
                password = regPassword;
            }

            if (username != null && password != null) {
                String auth = username + ":" + password;
                String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
                requestTemplate.header("Authorization", "Basic " + encodedAuth);
            }
        };
    }

    @Bean
    Request.Options feignOptions() {
        return new Request.Options(
                10,
                TimeUnit.MINUTES,
                10,
                TimeUnit.MINUTES,
                true);
    }

}
