package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileMailRequestDto {
    private byte[] archivo;
    private String nombreAdjunto;
}
