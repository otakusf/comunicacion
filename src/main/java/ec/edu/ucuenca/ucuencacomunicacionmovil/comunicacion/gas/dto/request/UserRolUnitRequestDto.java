package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas.dto.request;

import lombok.Data;

@Data
public class UserRolUnitRequestDto {
    private Long idApplication;
    private Long idRole;
    private Long idUnit;
    private String email;
    private String tipoAplicacion;
}
