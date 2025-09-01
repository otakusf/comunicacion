package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.personImage.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonImageResponseDTO {

    private Long personImageId;
    private String resolution;
    private String alfrescoId;

}
