package bg.autoservice.dto;

import bg.autoservice.enums.OrderStatus;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ReportedIssue;
import bg.autoservice.model.Vehicle;
import jakarta.persistence.OneToMany;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ServiceOrderToDto(
        UUID uuid,
        String vehicleVin,
        String createdByUser,
        LocalDateTime receivedAt,
        int odometer,
        OrderStatus orderStatus,
        LocalDateTime completedAt,
        //TODO Would it be necessary to send this data
        List<ReportedIssue>reportedIssueList,
        List<ConditionNote> conditionNoteList
) {
}
