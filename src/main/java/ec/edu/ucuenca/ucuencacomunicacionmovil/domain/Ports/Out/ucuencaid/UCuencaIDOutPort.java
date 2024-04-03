package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.Out.ucuencaid;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Estudiante;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;

public interface UCuencaIDOutPort {
    UCuencaID obtenerUCuencaIDMasReciente(String identificacion, Estudiante estudiante);
}
