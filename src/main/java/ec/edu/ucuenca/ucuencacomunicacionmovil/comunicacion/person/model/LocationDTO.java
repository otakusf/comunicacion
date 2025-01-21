package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;

import lombok.Data;

@Data
public class LocationDTO {
    private Integer locationId;
    private String name;
    private LocationDTO parent;
    private Integer depth;
}

