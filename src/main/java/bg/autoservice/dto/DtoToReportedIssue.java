package bg.autoservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record DtoToReportedIssue(
        @NotBlank
        String description
) {
}
