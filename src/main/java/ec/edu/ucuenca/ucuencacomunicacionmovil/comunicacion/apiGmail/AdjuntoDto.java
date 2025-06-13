package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdjuntoDto {

    private String archivo; // Contenido del archivo en Base64
    private String nombreAdjunto; // Nombre del archivo con su extensión (ej: "archivo.pdf")

}
