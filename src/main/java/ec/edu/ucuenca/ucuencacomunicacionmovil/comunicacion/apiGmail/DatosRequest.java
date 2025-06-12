package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DatosRequest {
    private byte[] qr;
    private String nombreAdjunto;
    private String asunto;
    private String contenido;
    private List<String> destinatarios;
}
