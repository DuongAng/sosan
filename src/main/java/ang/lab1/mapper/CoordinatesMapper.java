package ang.lab1.mapper;


import ang.lab1.domain.Coordinates;
import ang.lab1.dto.request.CoordinatesRequestDTO;
import ang.lab1.dto.response.CoordinatesResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CoordinatesMapper {
    CoordinatesMapper INSTANCE = Mappers.getMapper(CoordinatesMapper.class);

    @Mapping(target = "id", ignore = true)
    Coordinates toEntity(CoordinatesRequestDTO requestDTO);

    CoordinatesResponseDTO toResponseDTO(Coordinates coordinates);

    @Mapping(target = "id", ignore = true)
    void updateCoordinates(CoordinatesRequestDTO requestDTO, @MappingTarget Coordinates e);
}