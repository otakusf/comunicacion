package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alfresco.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ResponseAlfrescoDTO {
    /**
     * id code response
     */
    private String cod;
    /**
     * message of response of alfresco
     */
    private String mensaje;
    /**
     * id of response
     */
    private String id;
    /**
     * name of response
     */
    private String nombre;
}
