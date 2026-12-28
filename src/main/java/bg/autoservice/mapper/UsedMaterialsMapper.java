package bg.autoservice.mapper;


import bg.autoservice.dto.UsedMaterialsToDto;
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
}
