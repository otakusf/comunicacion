package ec.edu.ucuenca.arquetipo.domain.Ports.In;

import ec.edu.ucuenca.arquetipo.domain.Models.Entities.Person;

public interface PersonInPort {

    public Person createPerson(Person person);

}
