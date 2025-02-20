package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ComponenteCalificacion {

    @JsonProperty("cod_componente")
    private int codComponente;

    @JsonProperty("nombre_componente")
    private String nombreComponente;

    @JsonProperty("peso_nota")
    private int pesoNota;

    @JsonProperty("nota_porcentaje")
    private double notaPorcentaje;

    @JsonProperty("nota_final")
    private double notaFinal;

    @JsonProperty("cod_tip_nota")
    private String codTipNota;
}

