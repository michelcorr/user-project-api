package com.example.userapp.controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "User response payload")
public record UserResponse(
        @Schema(description = "User ID", example = "1")
        Long id,

        @Schema(description = "User email", example = "john.doe@email.com")
        String email,

        @Schema(description = "User full name", example = "John Doe")
        String name,

        @Schema(description = "User external projects")
        List<ExternalProjectResponse> projects
) {}
