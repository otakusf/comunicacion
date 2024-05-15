package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.alumni;

import ec.edu.ucuenca.util.exception.UCuencaException;

public interface AlumniService {

    String buscarAlumniPorCorreoParaApp(String correo) throws UCuencaException;
}
