package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl.UCuencaIDServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Estudiante;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.ucuencaid.UCuencaIDInPort;
import ec.edu.ucuenca.util.exception.UCuencaException;
import lombok.RequiredArgsConstructor;


public class UCuencaIDUseCase implements UCuencaIDInPort {

    private final UCuencaIDServiceImpl ucuencaIDService;

    public UCuencaIDUseCase() {
        final UCuencaIDMapperImpl mapper = new UCuencaIDMapperImpl();
        this.ucuencaIDService = new UCuencaIDServiceImpl(mapper, "");
    }
    @Override
    public UCuencaID ejecutar(String identificacion) throws UCuencaException {
        return ucuencaIDService.obtenerUCuencaIDMasReciente(identificacion);
    }
}
