package bg.autoservice.mapper;


import bg.autoservice.dto.ServiceWorkToDto;
import bg.autoservice.model.ServiceWork;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServiceWorkMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "price", target = "price")
    ServiceWorkToDto toDto(ServiceWork serviceWork);
}
