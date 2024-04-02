package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.Person;

public interface PersonInPort {

    public Person createPerson(Person person);

    public Person savePerson(Person Person);
}
