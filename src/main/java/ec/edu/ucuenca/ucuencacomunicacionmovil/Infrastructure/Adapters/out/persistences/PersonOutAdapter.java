package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.Out.PersonOutPort;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences.mappers.PersonEntityMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences.repositories.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class PersonOutAdapter implements PersonOutPort {

    private PersonRepository personRepository;
    private PersonEntityMapper personEntityMapper;

    @Override
    public Person save(Person person) {
        return personEntityMapper.Entityto(personRepository.save(personEntityMapper.toEntity(person)));
    }

    @Override
    public Person update(Person person) {
        return null;
    }

    @Override
    public void delete(Long idPerson) {

    }
}
