package bg.autoservice.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ServiceWorkToDto(

        //TODO Add validation annotations
        UUID uuid,
        String description,
        BigDecimal price
) {
}
