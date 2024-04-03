package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public abstract class GenericUCuencaIDMapper<T> {

    private static final Logger log = LoggerFactory.getLogger(GenericUCuencaIDMapper.class);
    protected Map<String, String> attributeMappings;
    protected Class<T> targetClass;

    protected GenericUCuencaIDMapper(Class<T> targetClass, Map<String, String> attributeMappings) {
        this.targetClass = targetClass;
        this.attributeMappings = attributeMappings;
    }

    public T entityToModel(ExternalUCuencaID externalUCuencaID) {
        try {
            T instance = targetClass.getDeclaredConstructor().newInstance();
            for (Field field : ExternalUCuencaID.class.getDeclaredFields()) {
                field.setAccessible(true);
                String targetFieldName = attributeMappings.getOrDefault(field.getName(), field.getName());
                Field targetField;
                try {
                    targetField = targetClass.getDeclaredField(targetFieldName);
                } catch (NoSuchFieldException e) {
                    log.warn("No field found in target class for name: " + targetFieldName);
                    continue;
                }
                targetField.setAccessible(true);
                targetField.set(instance, field.get(externalUCuencaID));
            }
            return instance;
        } catch (Exception e) {
            log.error("Error mapping ExternalUCuencaID to " + targetClass.getSimpleName(), e);
            return null;
        }
    }
}
