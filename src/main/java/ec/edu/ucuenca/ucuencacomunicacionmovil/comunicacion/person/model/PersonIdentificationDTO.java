package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model;

import lombok.Data;

@Data
public class PersonIdentificationDTO {
    private boolean isMain;
    private Integer identificationTypeId;
    private String identification;
    private String code;
}