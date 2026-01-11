package ang.lab2.mapper;

import ang.lab2.domain.Person;
import ang.lab2.dto.request.PersonRequestDTO;
import ang.lab2.dto.response.PersonResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(uses = {LocationMapper.class, CoordinatesMapper.class})
public interface PersonMapper {
    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    Person toEntity(PersonRequestDTO requestDTO);

    @Mapping(target = "createdBy", source = "createdBy.id")
    PersonResponseDTO toResponseDTO(Person person);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    void updatePerson(PersonRequestDTO requestDTO, @MappingTarget Person e);
}

