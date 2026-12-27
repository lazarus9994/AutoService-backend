package bg.autoservice.dto;

import bg.autoservice.enums.OrderStatus;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ReportedIssue;
import bg.autoservice.model.Vehicle;
import jakarta.persistence.OneToMany;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record DtoToServiceOrder(
        Vehicle vehicle,
        String createdByUser,
        int odometer,
        String reportedIssue,
        List<String> conditionNotes
) {
}
