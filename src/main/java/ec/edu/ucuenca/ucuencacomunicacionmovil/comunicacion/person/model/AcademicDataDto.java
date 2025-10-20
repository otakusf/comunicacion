package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;

import lombok.Data;

@Data
public class AcademicDataDto {
    private Long personId;
    private Long naturalPersonId;
    private String names;
    private String identification;
    private Long identificationTypeId;
    private String cellphoneNumber;
    private String institutionalEmail;
    private String bannerId;
}
