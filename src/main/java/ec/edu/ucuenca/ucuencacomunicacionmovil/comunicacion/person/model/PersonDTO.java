package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PersonDTO {
    private Integer personId;
    private List<PersonIdentificationDTO> personIdentifications;
    private String email;
    private String phoneNumber;
    private String cellphoneNumber;
    private LocalDate birthDate;
    private LocationDTO birthPlace;
    private String mainAddressLine;
    private String secondaryAddressLine;
    private String houseNumber;
    private LocationDTO addressLocation;
}
