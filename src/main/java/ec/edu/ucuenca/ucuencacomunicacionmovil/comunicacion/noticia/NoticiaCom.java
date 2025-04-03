package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.noticia;





import feign.codec.Decoder;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


import java.nio.charset.StandardCharsets;

@FeignClient(name = "noticia", url = "${url.noticia}", configuration = NoticiaCom.Configuration.class)
public interface NoticiaCom {
    Logger logger = LoggerFactory.getLogger(NoticiaCom.class);
    class Configuration {
        @Bean
        public Decoder feignDecoder() {
            return (response, type) -> {
                try {
                    String bodyStr = IOUtils.toString(response.body().asReader(StandardCharsets.UTF_8));
                    logger.info("Received response: {}", bodyStr);
                    return ResponseEntity.ok().contentType(MediaType.APPLICATION_XML).body(bodyStr);
                } catch (Exception e) {
                    logger.error("Error deserializing XML response", e); // Log the error
                    throw new RuntimeException("Error deserializing XML response", e);
                }
            };
        }
    }
    @GetMapping("/feed/noticias")
    ResponseEntity<String> getNoticias();
}

