package bg.autoservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record DtoToConditionNote(
        @NotEmpty
        List<@NotNull String> description
) {
}
