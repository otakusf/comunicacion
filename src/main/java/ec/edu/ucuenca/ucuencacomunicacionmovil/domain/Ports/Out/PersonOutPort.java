package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.Out;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;

public interface PersonOutPort {

    public Person save(Person person);
    public Person update(Person person);
    public void delete(Long idPerson);
}
