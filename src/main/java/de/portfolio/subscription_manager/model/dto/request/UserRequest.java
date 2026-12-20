package de.portfolio.subscription_manager.model.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank(message = "Email cannot be empty")
        @Email
        String email,

        @NotBlank(message = "Password cannot be empty")
        @Size(min = 8, message = "Password must be more 8 symbols")
        String password,

        @NotBlank(message = "Name cannot be empty")
        String fullName
) {
}
