package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import java.util.List;

public class EmailRequestFilesDto {
    private List<FileMailRequestDto> adjuntos;
    private String asunto;
    private String contenido;
    private List<String> destinatarios;
}
