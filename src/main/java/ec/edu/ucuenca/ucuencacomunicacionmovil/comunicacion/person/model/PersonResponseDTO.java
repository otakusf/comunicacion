package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;


import lombok.Data;

@Data
public class PersonResponseDTO {
    private PersonDTO person;
    private String names;
    private String firstName;
    private String firstLastName;
    private String secondName;
    private String secondLastName;
    private Boolean isDisabled;
    private Boolean isPatient;
    private Long naturalPersonId;
    private String photoId;
}