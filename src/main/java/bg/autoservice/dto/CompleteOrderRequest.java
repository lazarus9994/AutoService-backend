package bg.autoservice.dto;

import jakarta.validation.constraints.NotBlank;

public record CompleteOrderRequest(
        @NotBlank
        String handoverNote
) {
}
