package bg.autoservice.mapper;


import bg.autoservice.dto.DtoToVehicle;
import bg.autoservice.dto.VehicleToDto;
import bg.autoservice.model.Customer;
import bg.autoservice.model.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VehicleMapper {


    @Mapping(source = "customer.fullName", target = "customerFullName")
    @Mapping(source = "registrationNumber", target = "registrationNumber")
    @Mapping(source = "vin", target = "vin")
    @Mapping(source = "make", target = "make")
    @Mapping(source = "model", target = "model")
    @Mapping(source = "manufactureYear", target = "manufactureYear")
    VehicleToDto toDto(Vehicle vehicle);

    @Mapping(source = "customer", target = "customer")
    @Mapping(source = "vehicleToDto.registrationNumber", target = "registrationNumber")
    @Mapping(source = "vehicleToDto.vin", target = "vin")
    @Mapping(source = "vehicleToDto.make", target = "make")
    @Mapping(source = "vehicleToDto.model", target = "model")
    @Mapping(source = "vehicleToDto.manufactureYear", target = "manufactureYear")
    Vehicle toEntity(VehicleToDto vehicleToDto, Customer customer);
}
