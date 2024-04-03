package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Estudiante;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;


public interface UCuencaIDService {

      UCuencaID obtenerUCuencaIDMasReciente(String identificacion);



}
