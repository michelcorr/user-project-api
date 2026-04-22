package com.example.userapp.controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "External project response payload")
public record ExternalProjectResponse(
        @Schema(description = "Project ID", example = "project-123")
        String id,

        @Schema(description = "Project name", example = "CRM Integration")
        String name) {
}
