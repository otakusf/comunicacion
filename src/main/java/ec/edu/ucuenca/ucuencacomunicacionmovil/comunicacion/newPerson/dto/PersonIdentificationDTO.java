package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PersonIdentificationDTO {
    @JsonProperty
    private boolean isMain;
    private int identificationTypeId;
    private String identification;
    private String description; // Nullable
    private String code;
}

