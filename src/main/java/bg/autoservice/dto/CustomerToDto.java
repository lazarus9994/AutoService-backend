package bg.autoservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.UUID;

public record CustomerToDto(

        UUID uuid,
        @NotBlank
        String fullName,
        @NotBlank
        //TODO Add custom annotation for verification
        String phone,
        @Email
        String email,

        List<VehicleToDto> vehicleList
) {
}
