package de.portfolio.subscription_manager.model.dto.response;

import java.time.OffsetDateTime;

public record UserResponse(

        Long id,

        String email,

        String fullName,

        OffsetDateTime createdAt
) {
}
