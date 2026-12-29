package bg.autoservice.mapper;


import bg.autoservice.dto.DtoToServiceWork;
import bg.autoservice.dto.DtoToUsedMaterials;
import bg.autoservice.dto.UsedMaterialsToDto;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.ServiceWork;
import bg.autoservice.model.UsedMaterials;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsedMaterialsMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "price", target = "price")
    @Mapping(source = "quantity", target = "quantity")
    UsedMaterialsToDto toDto(UsedMaterials usedMaterials);

    @Mapping(source = "serviceOrder", target = "serviceOrder")
    @Mapping(source = "dto.description", target = "description")
    @Mapping(source = "dto.price", target = "price")
    @Mapping(source = "dto.quantity", target = "quantity")
    @Mapping(target = "uuid", ignore = true)
    UsedMaterials toEntity(DtoToUsedMaterials dto, ServiceOrder serviceOrder);
}
