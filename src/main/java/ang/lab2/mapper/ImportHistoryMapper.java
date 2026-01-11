package ang.lab2.mapper;

import ang.lab2.domain.ImportHistory;
import ang.lab2.dto.response.ImportHistoryResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ImportHistoryMapper {
    ImportHistoryMapper INSTANCE = Mappers.getMapper(ImportHistoryMapper.class);

    @Mapping(target = "userId", source = "user.id")
    ImportHistoryResponseDTO toResponseDTO(ImportHistory e);
}
