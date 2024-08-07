package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DatosRequest {
    private byte[] qr;
    private String nombreAdjunto;
    private String asunto;
    private String contenido;
    private List<String> destinatarios;
}

