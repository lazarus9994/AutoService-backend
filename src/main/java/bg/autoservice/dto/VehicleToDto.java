package bg.autoservice.dto;

import java.time.LocalDateTime;
import java.util.List;

public record VehicleToDto(

        String customerFullName,
        String registrationNumber,
        String vin,
        String make,
        String model,
        LocalDateTime manufactureYear,
        List<ServiceOrderToDto> serviceOrderToDto
) {
}
