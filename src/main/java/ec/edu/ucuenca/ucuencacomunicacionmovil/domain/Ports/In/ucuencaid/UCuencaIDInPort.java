package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.ucuencaid;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Estudiante;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.util.exception.UCuencaException;

public interface UCuencaIDInPort {
    UCuencaID ejecutar(String identificacion) throws UCuencaException;

}
