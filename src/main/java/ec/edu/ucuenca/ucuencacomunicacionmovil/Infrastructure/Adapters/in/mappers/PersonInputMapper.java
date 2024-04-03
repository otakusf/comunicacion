package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.in.mappers;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.in.Models.DTO.PersonDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = { PersonInputMapper.class })
public interface PersonInputMapper {
    Person dtoTo(PersonDto personDto);

    PersonDto toDto(Person person);
}
