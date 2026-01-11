package ang.lab2.mapper;


import ang.lab2.dto.response.AdminApplicationResponseDTO;
import ang.lab2.security.entity.AdminApplication;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AdminApplicationMapper {
    AdminApplicationMapper INSTANCE = Mappers.getMapper(AdminApplicationMapper.class);

    AdminApplicationResponseDTO toAdminApplicationResponseDTO(AdminApplication application);
}