package ec.edu.ucuenca.ucuencacomunicacionmovil.aplication.usecase.person;

import com.google.gson.JsonArray;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.person.PersonService;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http.CustomException;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.PersonInPort;

public class PersonUseCase implements PersonInPort {

    private final PersonService personService;

    public PersonUseCase() {
        this.personService = PersonServiceFactory.createService();
    }

    @Override
    public Person createPerson(Person person) {
        return null;
    }

    @Override
    public Person savePerson(Person person) { return null;}

    @Override
    public JsonArray getRoles(String token) {

        return personService.getRoles(token);
    }

    @Override
    public int getIdPersona(String identificacion) throws CustomException {
       try{
           return personService.getIdPersona(identificacion);
       } catch (CustomException e){
           throw e;
       }
    }



}
