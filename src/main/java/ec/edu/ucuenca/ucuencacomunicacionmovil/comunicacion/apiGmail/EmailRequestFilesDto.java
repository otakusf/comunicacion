package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailRequestFilesDto {
    private List<FileMailRequestDto> adjuntos;
    private String asunto;
    private String contenido;
    private List<String> destinatarios;
}
