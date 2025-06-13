package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.users.dto;

import lombok.Data;

@Data
public class UsersDataDTO {
    private String displayName;
    private String email;
    private String recoveryEmail;
    private String telephoneNumber;
    private boolean enabled;
    private String bannerId;
}
