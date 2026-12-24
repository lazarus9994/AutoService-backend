package bg.autoservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DtoToCustomer(
        @NotBlank
        String fullName,
        @NotBlank
        //TODO Add custom annotation for verification
        String phone,
        @Email
        String email
) {
}
