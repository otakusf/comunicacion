package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class NaturalPersonBasicDTO {

    @JsonProperty("personId")
    private Long personId;

    @JsonProperty("naturalPersonId")
    private Long naturalPersonId;

    @JsonProperty("names")
    private String names;

    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("secondName")
    private String secondName;

    @JsonProperty("firstLastName")
    private String firstLastName;

    @JsonProperty("secondLastName")
    private String secondLastName;

    @JsonProperty("identification")
    private String identification;

    @JsonProperty("identificationTypeId")
    private Long identificationTypeId;
}
