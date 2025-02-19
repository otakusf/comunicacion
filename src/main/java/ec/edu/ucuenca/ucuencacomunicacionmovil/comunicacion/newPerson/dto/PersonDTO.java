package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class PersonDTO {
    private Integer personId; // Nullable
    private List<PersonIdentificationDTO> personIdentifications;
    private String email;
    private String phoneNumber; // Nullable
    private String cellphoneNumber; // Nullable
    @JsonFormat(pattern = "yyyy-MM-dd") // Matches the format in your JSON
    private LocalDate birthDate;
    private LocationDTO birthPlace;
    private String mainAddressLine;
    private String secondaryAddressLine; // Nullable
    private String houseNumber; // Nullable
    private LocationDTO addressLocation;
}

