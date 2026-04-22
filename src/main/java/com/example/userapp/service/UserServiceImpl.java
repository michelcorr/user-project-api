package com.example.userapp.service;

import com.example.userapp.controller.dto.request.ExternalProjectRequest;
import com.example.userapp.controller.dto.request.CreateUserRequest;
import com.example.userapp.controller.dto.request.UpdateUserRequest;
import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.controller.dto.response.UserResponse;
import com.example.userapp.exception.BusinessException;
import com.example.userapp.exception.NotFoundException;
import com.example.userapp.mapper.ExternalProjectMapper;
import com.example.userapp.mapper.UserMapper;
import com.example.userapp.model.ExternalProject;
import com.example.userapp.model.User;
import com.example.userapp.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    private static final Logger log =
            LoggerFactory.getLogger(UserService.class);

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final UserMapper userMapper;
    private final ExternalProjectMapper externalProjectMapper;

    public UserServiceImpl(PasswordEncoder encoder, UserRepository repository, UserMapper userMapper, ExternalProjectMapper externalProjectMapper) {
        this.encoder = encoder;
        this.repository = repository;
        this.userMapper = userMapper;
        this.externalProjectMapper = externalProjectMapper;
    }

    @Transactional
    public UserResponse create(CreateUserRequest request) {

        log.info("Creating user email={}", request.email());

        User user = userMapper.toEntity(request);

        validateEmail(user.getEmail());

        user.setPassword(encoder.encode(user.getPassword()));

        if (user.getProjects() != null) {
            user.getProjects().forEach(p -> p.setUser(user));
        }

        User created = repository.save(user);

        return userMapper.toResponse(created);
    }

    @Override
    public UserResponse find(Long id) {
        log.info("Finding user id={}", id);

        User user = findOrFail(id);

        return userMapper.toResponse(user);
    }

    private User findOrFail(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public List<UserResponse> listAll() {

        log.info("Listing all users");

        List<User> users = repository.findAll();
        return userMapper.toResponseList(users);
    }

    public List<ExternalProjectResponse> listProjects(Long id) {

        log.info("Listing projects for user id={}", id);

        User user = findOrFail(id);

        List<ExternalProject> projects = user.getProjects();

        return externalProjectMapper.toResponseList(projects);
    }

    @Transactional
    public UserResponse update(Long id, UpdateUserRequest request) {

        log.info("Updating user id={}", id);

        User user = findOrFail(id);

        validateEmail(request.email());

        userMapper.updateUserFromRequest(request, user);


        if (request.password() != null) {
            user.setPassword(encoder.encode(request.password()));
        }

        User userUpdated = repository.save(user);

        return userMapper.toResponse(userUpdated);
    }

    @Transactional
    public void delete(Long id) {

        log.warn("Deleting user id={}", id);

        User user = findOrFail(id);

        repository.deleteById(user.getId());
    }

    private void validateEmail(String email) {

        if (repository.findByEmail(email).isPresent()) {
            throw new BusinessException("Email already in use");
        }
    }

    @Transactional
    public ExternalProjectResponse addProject(Long userId, ExternalProjectRequest project) {

        log.info("Adding project to user id={}", userId);

        User user = findOrFail(userId);

        ExternalProject newProject = externalProjectMapper.toEntity(project);

        user.addProject(newProject);

        repository.save(user);

        return externalProjectMapper.toResponse(newProject);
    }
}