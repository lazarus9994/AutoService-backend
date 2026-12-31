package bg.autoservice.mapper;


import bg.autoservice.dto.DtoToServiceOrder;
import bg.autoservice.dto.ServiceOrderDetailsDto;
import bg.autoservice.dto.ServiceOrderToDto;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ReportedIssueMapper.class, ConditionNoteMapper.class, ServiceWorkMapper.class, UsedMaterialsMapper.class})
public interface ServiceOrderMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "vehicle.vin", target = "vehicleVin")
    @Mapping(source = "createdByUser", target = "createdByUser")
    @Mapping(source = "receivedAt", target = "receivedAt")
    @Mapping(source = "odometer", target = "odometer")
    @Mapping(source = "orderStatus", target = "orderStatus")
    @Mapping(source = "completedAt", target = "completedAt")
    ServiceOrderToDto toDto(ServiceOrder serviceOrder);

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "vehicle.vin", target = "vehicleVin")
    @Mapping(source = "createdByUser", target = "createdByUser")
    @Mapping(source = "receivedAt", target = "receivedAt")
    @Mapping(source = "odometer", target = "odometer")
    @Mapping(source = "orderStatus", target = "orderStatus")
    @Mapping(source = "completedAt", target = "completedAt")
    @Mapping(source = "reportedIssueList", target = "reportedIssueList")
    @Mapping(source = "conditionNoteList", target = "conditionNoteList")
    @Mapping(source = "serviceWorkList", target = "serviceWorkList")
    @Mapping(source = "usedMaterialsList", target = "usedMaterialsList")
    ServiceOrderDetailsDto toDetailsDto(ServiceOrder serviceOrder);


    @Mapping(source = "vehicle", target = "vehicle")
    @Mapping(source = "dtoToServiceOrder.odometer", target = "odometer")
    @Mapping(source = "principalName", target = "createdByUser")
    @Mapping(source = "dtoToServiceOrder.reportedIssue", target = "reportedIssueList", ignore = true)
    @Mapping(source = "dtoToServiceOrder.conditionNotes", target = "conditionNoteList", ignore = true)
    ServiceOrder toEntity(DtoToServiceOrder dtoToServiceOrder, Vehicle vehicle, String principalName);

}
