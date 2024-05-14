package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person;

import com.google.gson.JsonArray;
import ec.edu.ucuenca.ms_app_ucuenca.dto.GasTokenUsuario;
import ec.edu.ucuenca.ms_sga_persona.modelado.dto.EmpleadoUcuencaIDDTO;

import java.util.List;

public interface PersonService {

//    List<EmpleadoUcuencaIDDTO> recuperarEmpleadosParaCrearUcuencaIDMasivo();


    JsonArray getRoles(String gasTokenUsuario);
    int getIdPersona(String gasTokenUsuario);
    List<EmpleadoUcuencaIDDTO> getEmployeeToCreateUCuencaIDMasive();

}
