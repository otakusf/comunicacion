package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.GenericUCuencaIDMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.UCuencaIDMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class UCuencaIDMapperImpl extends GenericUCuencaIDMapper<UCuencaID> implements UCuencaIDMapper {

    static final Map<String, String> UCuencaIDMappings = new HashMap<>();
    static {

        UCuencaIDMappings.put("codigo", "codigo");
        UCuencaIDMappings.put("identificacion", "identificacion");
        UCuencaIDMappings.put("fechaEmision", "fechaEmision");
        UCuencaIDMappings.put("fechaCaducidad", "fechaCaducidad");
        UCuencaIDMappings.put("vigente", "vigente");
        UCuencaIDMappings.put("firma", "firma");
    }
    public UCuencaIDMapperImpl() {
        super(UCuencaID.class, UCuencaIDMappings);
    }
    @Override
    public UCuencaID mapToUCuencaID(ExternalUCuencaID externalUCuencaID) {
        return this.entityToModel(externalUCuencaID);
    }
}
