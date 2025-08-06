package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Data;

@Data
public class AcademicDataDTO {
    private Long personId;
    private Long naturalPersonId;
    private String names;
    private String identification;
    private Long identificationTypeId;
    private String cellphoneNumber;
    private String phoneNumber;
    private String email;
    private String institutionalEmail;
    private String bannerId;
}
