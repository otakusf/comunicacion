package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UniversityMemberDTO {
    private Long personId;
    private Long naturalPersonId;
    private String names;
    private String identification;
    private Integer identificationTypeId;
    private String cellphoneNumber;
    private String phoneNumber;
    private String email;
    private String institutionalEmail;
    private String bannerId;
    private String firstNames;
    private String lastNames;
}
