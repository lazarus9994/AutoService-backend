package bg.autoservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DtoToVehicle(
        @NotBlank
        String customerFullName,
        @NotBlank
        String registrationNumber,
        @NotBlank
        String vin,
        @NotBlank
        String make,
        @NotBlank
        String model,
        @NotNull
        LocalDateTime manufactureYear
) {
}
