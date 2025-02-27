package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.sra.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MarcasPorRegistrarDTO {
    private String  usuario;
    private int     codigoUbicacion;
    private boolean esEntrada;
    private String  dispositivo;
    private String  fecha;
}