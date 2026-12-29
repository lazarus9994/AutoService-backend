package bg.autoservice.mapper;


import bg.autoservice.dto.DtoToServiceWork;
import bg.autoservice.dto.ServiceWorkToDto;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.ServiceWork;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServiceWorkMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "price", target = "price")
    ServiceWorkToDto toDto(ServiceWork serviceWork);

    @Mapping(source = "serviceOrder", target = "serviceOrder")
    @Mapping(source = "dto.description", target = "description")
    @Mapping(source = "dto.price", target = "price")
    @Mapping(target = "uuid", ignore = true)
    ServiceWork toEntity(DtoToServiceWork dto, ServiceOrder serviceOrder);
}
