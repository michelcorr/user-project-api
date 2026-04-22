package com.example.userapp.controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for creating a user")
public record CreateUserRequest(
        @Schema(description = "User email", example = "john.doe@email.com")
        @Email
        @NotBlank
        String email,

        @Schema(description = "User password", example = "Strong@123")
        @NotBlank
        @Size(min = 6, max = 129)
        String password,

        @Schema(description = "User full name", example = "John Doe")
        @Size(max = 120)
        String name) {
}
