package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;


import lombok.Data;

@Data
public class PersonResponseDTO {
    private PersonDTO person;
    private String firstNames;
    private String lastNames;
    private Boolean isDisabled;
    private Boolean isPatient;
    private Long naturalPersonId;
    private String photoId;
}