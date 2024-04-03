package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences.mappers;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.persistences.entities.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PersonEntityMapper {
    Person Entityto(PersonEntity personEntity);

    PersonEntity toEntity(Person person);
}
