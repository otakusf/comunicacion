package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Alumni {
    private Long alumniId;
    private Long personId;
    private Long typeId;
    private String imgUrl;
    private boolean agreeEmail;
    private boolean isRecovered;
}
