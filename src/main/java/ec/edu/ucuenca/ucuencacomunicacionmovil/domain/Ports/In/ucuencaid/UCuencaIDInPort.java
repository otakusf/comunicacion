package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.ucuencaid;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Estudiante;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;

public interface UCuencaIDInPort {
    UCuencaID obtenerUCuencaIDMasReciente(String identificacion, Estudiante estudiante);

}
