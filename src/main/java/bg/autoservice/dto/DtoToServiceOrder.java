package bg.autoservice.dto;

import java.util.List;

public record DtoToServiceOrder(
        String vehicleVin,
        String createdByUser,
        int odometer,
        String reportedIssue,
        List<String> conditionNotes
) {
}
