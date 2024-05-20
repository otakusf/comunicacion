package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Supplier;

@Configuration
@ConditionalOnMissingBean
public class DynamicUrlInterceptor implements RequestInterceptor {
    private final Supplier<String> urlSupplier;

    public DynamicUrlInterceptor(Supplier<String> urlSupplier) {
        this.urlSupplier = urlSupplier;
    }

    @Override
    public void apply(RequestTemplate template) {
        String url = urlSupplier.get();
        if (url != null) {
            template.target(url);
        }
    }
}
