package bg.autoservice.dto;

import bg.autoservice.enums.OrderStatus;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ReportedIssue;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ServiceOrderDetailsDto(
        UUID uuid,
        String vehicleVin,
        String createdByUser,
        LocalDateTime receivedAt,
        int odometer,
        OrderStatus orderStatus,
        LocalDateTime completedAt,
        List<ReportedIssueToDto> reportedIssueList,
        List<ConditionNoteToDto> conditionNoteList,
        List<ServiceWorkToDto> serviceWorkList,
        List<UsedMaterialsToDto> usedMaterialsList
) {
}
