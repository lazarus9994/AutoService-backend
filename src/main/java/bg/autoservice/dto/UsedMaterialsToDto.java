package bg.autoservice.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record UsedMaterialsToDto(
        UUID uuid,
        String description,
        BigDecimal price,
        BigDecimal quantity
) {
}
