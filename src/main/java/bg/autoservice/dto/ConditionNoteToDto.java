package bg.autoservice.dto;

import bg.autoservice.enums.ConditionNoteStage;

import java.util.List;
import java.util.UUID;

public record ConditionNoteToDto(
        UUID uuid,
        List<String> description,
        ConditionNoteStage conditionNoteStage
) {
}
