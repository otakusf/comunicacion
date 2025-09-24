package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas.dto.request;

import lombok.Data;

@Data
public class RemoveUserAccessRequestDto {
    String email;
    Long idRole;
    Long idApplication;
    Long idUnit;
}
