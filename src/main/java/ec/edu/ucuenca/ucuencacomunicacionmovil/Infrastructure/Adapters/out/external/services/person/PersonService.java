package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person;

import com.google.gson.JsonArray;
import ec.edu.ucuenca.ms_app_ucuenca.dto.GasTokenUsuario;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.CustomException;

import java.util.List;

public interface PersonService {

//    List<EmpleadoUcuencaIDDTO> recuperarEmpleadosParaCrearUcuencaIDMasivo();


    JsonArray getRoles(String gasTokenUsuario);
    int getIdPersona(String gasTokenUsuario) throws CustomException;


}
