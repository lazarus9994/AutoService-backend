package bg.autoservice.mapper;


import bg.autoservice.dto.DtoToServiceOrder;
import bg.autoservice.dto.ServiceOrderToDto;
import bg.autoservice.enums.OrderStatus;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ReportedIssue;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ServiceOrderMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "vehicle.vin", target = "vehicleVin")
    @Mapping(source = "createdByUser", target = "createdByUser")
    @Mapping(source = "receivedAt", target = "receivedAt")
    @Mapping(source = "odometer", target = "odometer")
    @Mapping(source = "orderStatus", target = "orderStatus")
    @Mapping(source = "completedAt", target = "completedAt")
    @Mapping(source = "reportedIssueList", target = "reportedIssueList")
    @Mapping(source = "conditionNoteList", target = "conditionNoteList")
    ServiceOrderToDto toDto(ServiceOrder serviceOrder);


    @Mapping(source = "vehicle", target = "vehicle")
    @Mapping(source = "createdByUser", target = "createdByUser")
    @Mapping(source = "odometer", target = "odometer")
    @Mapping(source = "reportedIssue", target = "reportedIssueList", ignore = true)
    @Mapping(source = "conditionNotes", target = "conditionNoteList", ignore = true)
    ServiceOrder toEntity(DtoToServiceOrder dtoToServiceOrder);

}
