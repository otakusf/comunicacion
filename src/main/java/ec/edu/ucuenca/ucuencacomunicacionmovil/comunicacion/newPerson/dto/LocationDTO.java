package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocationDTO {
    /**
     * id location
     */
    private Integer locationId;
    /**
     * name location
     */
    private String name;
    /**
     * parent location
     */
    private LocationDTO parent;
    /**
     * Department
     */
    private Integer depth;
}

