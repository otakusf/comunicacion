package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Data;

@Data
public class PersonDataUcuencaID {
    private Long personId;
    private String names;
    private String firstName;
    private String secondName;
    private String firstLastName;
    private String secondLastName;
    private String identification;
    private Long identificationTypeId;
    private String cellphoneNumber;
    private String phoneNumber;
    private String institutionalEmail;
    private String photoId;
}
