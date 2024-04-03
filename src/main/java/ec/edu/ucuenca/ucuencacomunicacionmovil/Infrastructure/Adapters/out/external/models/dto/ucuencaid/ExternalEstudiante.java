package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid;


import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Carrera;
import lombok.NoArgsConstructor;

import java.util.List;
@NoArgsConstructor
public class ExternalEstudiante {
    private String nombreCompleto;
    private String correoInstitucional;
    private String periodoMatriculado;
    private String fotoURL;
    public String celular;
    public String tipoSangre;
    public String fechaNacimiento;
    public List<Carrera> carreras;

    public String toString(){
        return "Estudiante { nombreCompleto=" + this.nombreCompleto + ", correoInstitucional=" + this.correoInstitucional + ", periodoMatriculado=" + this.periodoMatriculado + ", fotoURL=" + this.fotoURL + ", celular=" + this.celular + ", tipoSangre=" + this.tipoSangre + ", fechaNacimiento=" + this.fechaNacimiento + ", carreras=" + this.carreras + " }";
    }
}
