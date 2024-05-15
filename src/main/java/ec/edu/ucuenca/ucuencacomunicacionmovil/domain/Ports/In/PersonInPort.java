package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In;

import com.google.gson.JsonArray;
import ec.edu.ucuenca.ms_app_ucuenca.dto.GasTokenUsuario;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.CustomException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;

public interface PersonInPort {

    public Person createPerson(Person person);

    public Person savePerson(Person Person);

    public JsonArray getRoles(String token);

    public int getIdPersona(String gasTokenUsuario) throws CustomException;

}
