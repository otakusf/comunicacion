package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

@Configuration
@Primary
@PropertySource("classpath:application.properties")
public class FeignConfiguration {
}
