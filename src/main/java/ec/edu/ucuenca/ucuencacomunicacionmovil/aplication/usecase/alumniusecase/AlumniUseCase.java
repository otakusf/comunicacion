package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase.alumniusecase;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.alumni.AlumniInPort;
//import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.impl.*;
//import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.impl.AlumniServiceImpl;

public class AlumniUseCase implements AlumniInPort{
    
    private final ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni.AlumniService alumniService;
    public AlumniUseCase() {
        this.alumniService = AlumniServiceFactory.createService();
    }

    @Override
    public String buscarAlumniPorCorreoParaApp(String correo) throws Exception {
        return alumniService.buscarAlumniPorCorreoParaApp(correo);
    }

}
