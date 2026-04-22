package com.example.userapp.controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for creating an external project")
public record ExternalProjectRequest(

        @Schema(description = "Project unique identifier", example = "project-123")
        @NotBlank
        String id,

        @Schema(description = "Project name", example = "CRM Integration")
        @NotBlank
        @Size(max = 120)
        String name) {
}
