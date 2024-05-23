package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;

public class DynamicUrlInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        String dynamicUrl ="https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api/";
        requestTemplate.target(dynamicUrl);
    }
}
