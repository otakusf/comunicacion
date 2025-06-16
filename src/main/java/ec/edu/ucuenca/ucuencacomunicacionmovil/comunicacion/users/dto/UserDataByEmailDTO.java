package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.users.dto;

import lombok.Data;

@Data
public class UserDataByEmailDTO {
    private String displayName;
    private String email;
    private String recoveryEmail;
    private String personalIdentification;
    private boolean enabled;
    private String bannerId;
}
