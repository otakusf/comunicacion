package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.users.dto;

import lombok.Data;

@Data
public class UserAccountDto {
    private String names;
    private String surnames;
    private String displayName;
    private String email;
    private String recoveryEmail;
    private String telephoneNumber;
    private boolean enabled;
    private String personalIdentification;
    private String bannerId;
    private String title;
    private String password;
}
