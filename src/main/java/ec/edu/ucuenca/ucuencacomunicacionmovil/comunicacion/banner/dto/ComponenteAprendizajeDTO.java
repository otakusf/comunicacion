package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ComponenteAprendizajeDTO {
    @JsonProperty("cod_comp_apren")
    private String codComponente;
    @JsonProperty("permite_colaboracion")
    private String permiteColaboracion;
    @JsonProperty("cod_desc")
    private String codDescripcion;

}
