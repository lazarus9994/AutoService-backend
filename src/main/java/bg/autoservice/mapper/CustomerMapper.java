package bg.autoservice.mapper;


import bg.autoservice.dto.CustomerToDto;
import bg.autoservice.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring", uses = VehicleMapper.class)
public interface CustomerMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "phone", target = "phone")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "vehicleList", target = "vehicleList")
    CustomerToDto toDto(Customer customer);

    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "phone", target = "phone")
    @Mapping(source = "email", target = "email")
    Customer toEntity(CustomerToDto customerDto);
}
