package bg.autoservice.dto;

import bg.autoservice.enums.OrderStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record ServiceOrderToDto(
        UUID uuid,
        String vehicleVin,
        String createdByUser,
        LocalDateTime receivedAt,
        int odometer,
        OrderStatus orderStatus,
        LocalDateTime completedAt
) {
}
