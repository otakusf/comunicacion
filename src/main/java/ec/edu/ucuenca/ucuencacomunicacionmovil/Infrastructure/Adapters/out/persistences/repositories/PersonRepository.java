package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences.repositories;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences.entities.PersonEntity;
import org.springframework.data.repository.CrudRepository;

public interface PersonRepository extends CrudRepository<PersonEntity,Long> {
}
