package com.example.userapp.controller;

import com.example.userapp.controller.dto.request.CreateUserRequest;
import com.example.userapp.controller.dto.request.ExternalProjectRequest;
import com.example.userapp.controller.dto.request.UpdateUserRequest;
import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.controller.dto.response.UserResponse;

import com.example.userapp.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(
            @Valid @RequestBody CreateUserRequest request) {

        log.info("POST /users - create user request received email={}", request.email());

        UserResponse created = service.create(request);

        log.info("POST /users - user created id={}", created.id());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> find(@PathVariable Long id) {

        log.info("GET /users/{} - request received", id);

        UserResponse user = service.find(id);

        log.info("GET /users/{} - user found", id);

        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> listAll() {

        log.info("GET /users - list all users request received");

        List<UserResponse> users = service.listAll();

        log.info("GET /users - {} users returned", users.size());

        return ResponseEntity.ok(users);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {

        log.info("PUT /users/{} - update request received", id);

        UserResponse updated = service.update(id, request);

        log.info("PUT /users/{} - user updated", id);

        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        log.warn("DELETE /users/{} - delete request received", id);

        service.delete(id);

        log.warn("DELETE /users/{} - user deleted", id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/projects")
    public ResponseEntity<ExternalProjectResponse> addProject(
            @PathVariable Long id,
            @Valid @RequestBody ExternalProjectRequest projectRequest) {

        log.info("POST /users/{}/projects - add project request received projectId={}",
                id, projectRequest.id());

        ExternalProjectResponse created = service.addProject(id, projectRequest);

        log.info("POST /users/{}/projects - project added projectId={}",
                id, created.id());


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }


    @GetMapping("/{id}/projects")
    public ResponseEntity<List<ExternalProjectResponse>> listProjects(
            @PathVariable Long id) {

        log.info("GET /users/{}/projects - request received", id);

        List<ExternalProjectResponse> projects = service.listProjects(id);

        log.info("GET /users/{}/projects - {} projects returned",
                id, projects.size());

        return ResponseEntity.ok(projects);
    }
}
