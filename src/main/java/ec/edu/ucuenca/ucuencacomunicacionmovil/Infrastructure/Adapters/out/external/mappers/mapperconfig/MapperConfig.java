package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.mapperconfig;


import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.UCuencaIDMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public UCuencaIDMapper ucuencaIDMapper() {
        return new UCuencaIDMapperImpl();
    }
}
