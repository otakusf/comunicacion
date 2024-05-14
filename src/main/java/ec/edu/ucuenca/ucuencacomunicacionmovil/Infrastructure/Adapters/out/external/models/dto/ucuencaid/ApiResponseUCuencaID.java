package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ApiResponseUCuencaID {
    private String status;
    private String message;
    private List<ExternalUCuencaID> objeto;

}
