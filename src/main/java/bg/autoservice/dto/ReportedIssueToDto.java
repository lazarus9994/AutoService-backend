package bg.autoservice.dto;

import java.util.List;
import java.util.UUID;

public record ReportedIssueToDto(
        UUID uuid,
        List<String> description
) {
}
