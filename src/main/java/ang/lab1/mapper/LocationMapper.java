package ang.lab1.mapper;

import ang.lab1.domain.Location;
import ang.lab1.dto.request.LocationRequestDTO;
import ang.lab1.dto.response.LocationResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface LocationMapper {
    LocationMapper INSTANCE = Mappers.getMapper(LocationMapper.class);

    @Mapping(target = "id", ignore = true)
    Location toEntity(LocationRequestDTO requestDTO);

    LocationResponseDTO toResponseDTO(Location location);

    @Mapping(target = "id", ignore = true)
    void updateLocation(LocationRequestDTO requestDTO, @MappingTarget Location e);
}
