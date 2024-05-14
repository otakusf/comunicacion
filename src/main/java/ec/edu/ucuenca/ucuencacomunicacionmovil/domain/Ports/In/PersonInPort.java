package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In;

import com.google.gson.JsonArray;
import ec.edu.ucuenca.ms_app_ucuenca.dto.GasTokenUsuario;
import ec.edu.ucuenca.ms_sga_persona.modelado.dto.EmpleadoUcuencaIDDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;

import java.util.List;

public interface PersonInPort {

    public Person createPerson(Person person);

    public Person savePerson(Person Person);

    public JsonArray getRoles(String token);

    public int getIdPersona(String gasTokenUsuario) throws Exception;

    public List<EmpleadoUcuencaIDDTO> getEmployeeToCreateUCuencaIDMasive();
}
