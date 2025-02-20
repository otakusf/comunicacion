package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ComponenteCalificacion {
    private int codComponente;
    private String nombreComponente;
    private int pesoNota;
    private double notaPorcentaje;
    private double notaFinal;
    private String codTipNota;
}
