package bg.autoservice.dto;

import java.time.LocalDateTime;

public record VehicleToDto(

        String customerFullName,
        String registrationNumber,
        String vin,
        String make,
        String model,
        LocalDateTime manufactureYear
) {
}
