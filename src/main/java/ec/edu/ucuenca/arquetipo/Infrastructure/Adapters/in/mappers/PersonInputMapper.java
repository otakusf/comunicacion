package ec.edu.ucuenca.arquetipo.Infrastructure.Adapters.in.mappers;

import ec.edu.ucuenca.arquetipo.domain.Models.Entities.Person;
import ec.edu.ucuenca.arquetipo.Infrastructure.Adapters.in.Models.DTO.PersonDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = { PersonInputMapper.class })
public interface PersonInputMapper {
    Person dtoTo(PersonDto personDto);

    PersonDto toDto(Person person);
}
