package com.example.userapp.service;

import com.example.userapp.controller.dto.request.ExternalProjectRequest;
import com.example.userapp.controller.dto.request.CreateUserRequest;
import com.example.userapp.controller.dto.request.UpdateUserRequest;
import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.controller.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse create(CreateUserRequest user);

    UserResponse find(Long id);

    List<UserResponse> listAll();

    List<ExternalProjectResponse> listProjects(Long id);

    UserResponse update(Long id, UpdateUserRequest user);

    void delete(Long id);

    ExternalProjectResponse addProject(Long userId, ExternalProjectRequest project);
}
