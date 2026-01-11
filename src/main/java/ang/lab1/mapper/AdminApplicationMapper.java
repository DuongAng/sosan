package ang.lab1.mapper;


import ang.lab1.dto.response.AdminApplicationResponseDTO;
import ang.lab1.security.entity.AdminApplication;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AdminApplicationMapper {
    AdminApplicationMapper INSTANCE = Mappers.getMapper(AdminApplicationMapper.class);

    AdminApplicationResponseDTO toAdminApplicationResponseDTO(AdminApplication application);
}