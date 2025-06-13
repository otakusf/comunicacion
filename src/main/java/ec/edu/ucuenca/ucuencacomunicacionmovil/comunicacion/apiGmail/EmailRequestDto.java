package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmailRequestDto {

    private String asunto;
    private String contenido;
    private List<String> destinatarios;
    private List<AdjuntoDto> adjuntos;
}
