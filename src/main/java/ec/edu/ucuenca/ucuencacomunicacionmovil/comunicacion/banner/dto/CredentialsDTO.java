package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CredentialsDTO {
    @JsonProperty("credentials")
    private List<Credential> credentials;
}
