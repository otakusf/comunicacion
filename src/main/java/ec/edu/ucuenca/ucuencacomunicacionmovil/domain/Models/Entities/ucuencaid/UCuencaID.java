package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UCuencaID {
    private Estudiante estudiante;
    private String codigo;
    private String identificacion;
    private String fechaEmision;
    private String fechaCaducidad;
    private Boolean vigente;
    private String firma;

    public String toString(){
        return "UCuencaID { estudiante=" + this.estudiante + ", codigo=" + this.codigo + ", identificacion=" + this.identificacion + ", fechaEmision=" + this.fechaEmision + ", fechaCaducidad=" + this.fechaCaducidad + ", vigente=" + this.vigente + ", firma=" + this.firma + " }";
    }


}
