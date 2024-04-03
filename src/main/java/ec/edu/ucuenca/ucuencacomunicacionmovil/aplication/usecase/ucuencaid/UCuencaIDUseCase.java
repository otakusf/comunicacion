package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase.ucuencaid;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Estudiante;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.ucuencaid.UCuencaIDInPort;

public class UCuencaIDUseCase implements UCuencaIDInPort {

    @Override
    public UCuencaID obtenerUCuencaIDMasReciente(String identificacion, Estudiante estudiante) {
        return null;
    }
}
