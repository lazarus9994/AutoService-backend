package bg.autoservice.dto;

import bg.autoservice.model.Vehicle;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record CustomerToDto(

        @NotBlank
        String fullName,
        @NotBlank
        //TODO Add custom annotation for verification
        String phone,
        @Email
        String email,

        List<Vehicle> vehicleList
) {
}
