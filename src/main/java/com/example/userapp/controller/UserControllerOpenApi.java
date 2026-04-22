package com.example.userapp.controller;

import com.example.userapp.controller.dto.request.CreateUserRequest;
import com.example.userapp.controller.dto.request.ExternalProjectRequest;
import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.controller.dto.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Users", description = "User management operations")
public interface UserControllerOpenApi {

    @Operation(summary = "Create user")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User created"),
            @ApiResponse(responseCode = "400", description = "Validation error"),
            @ApiResponse(responseCode = "409", description = "Email already exists")
    })
    ResponseEntity<UserResponse> create(CreateUserRequest request);

    @Operation(summary = "Get user by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User found"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    ResponseEntity<UserResponse> find(Long id);

    @Operation(summary = "List all users")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Users retrieved successfully")
    })
    ResponseEntity<List<UserResponse>> listAll();

    @Operation(summary = "Update user")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User updated successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    ResponseEntity<UserResponse> update(Long id, CreateUserRequest request);

    @Operation(summary = "Delete user")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    ResponseEntity<Void> delete(Long id);

    @Operation(summary = "Add external project to user")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Project added successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "409", description = "Project already exists for user"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    ResponseEntity<ExternalProjectResponse> addProject(Long id, ExternalProjectRequest dto);

    @Operation(summary = "Get user external projects")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Projects retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    ResponseEntity<List<ExternalProjectResponse>> listProjects(Long id);
}
