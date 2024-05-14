package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.UCuencaIDService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.ApiResponse;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.HttpClientService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums.NombreServiciosEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;




@Service
public class UCuencaIDServiceImpl implements UCuencaIDService {

    private static final Logger logger = Logger.getLogger(UCuencaIDServiceImpl.class.getName());
    private final UCuencaIDMapperImpl mapper;
    private final HttpClientService httpClientService;

    @Autowired
    public UCuencaIDServiceImpl(UCuencaIDMapperImpl mapper, HttpClientService httpClientService) {
        this.mapper = mapper;
        this.httpClientService = httpClientService;
    }
    @Override
    public UCuencaID obtenerUCuencaIDMasReciente(String identificacion ) {
        try{
                String response = httpClientService.performGetRequest("ucuencaid/buscar/porIdentificacion/" + identificacion + "?n=1", NombreServiciosEnum.MS_UCUENCAID.getCode());
                Gson gson = new Gson();
                ApiResponse<List<ExternalUCuencaID>> apiResponse = gson.fromJson(response, new TypeToken<ApiResponse<List<ExternalUCuencaID>>>(){}.getType());

                if (apiResponse != null && apiResponse.getObjeto() != null && !apiResponse.getObjeto().isEmpty()) {
                    ExternalUCuencaID externalUCuencaID = apiResponse.getObjeto().get(0); // Obtén el
                    return this.mapper.mapToUCuencaID(externalUCuencaID);
                }
                return null;
        } catch (Exception e) {
                logger.log(Level.SEVERE, "[obtenerUCuencaID] Imposible obtener UCuencaID para " + identificacion, e);
                return null;
        }


    }
}
