package com.example.userapp.service;

import com.example.userapp.controller.dto.request.CreateUserRequest;
import com.example.userapp.controller.dto.request.ExternalProjectRequest;
import com.example.userapp.controller.dto.request.UpdateUserRequest;
import com.example.userapp.controller.dto.response.UserResponse;
import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.exception.BusinessException;
import com.example.userapp.exception.NotFoundException;
import com.example.userapp.factory.UserTestFactory;
import com.example.userapp.mapper.ExternalProjectMapper;
import com.example.userapp.mapper.UserMapper;
import com.example.userapp.model.ExternalProject;
import com.example.userapp.model.User;
import com.example.userapp.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@MockitoSettings(strictness = Strictness.LENIENT)
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock private UserRepository repository;
    @Mock private PasswordEncoder encoder;
    @Mock private UserMapper userMapper;
    @Mock private ExternalProjectMapper externalProjectMapper;

    @InjectMocks
    private UserServiceImpl service;

    @Test
    void shouldCreateUser_whenEmailDoesNotExist() {

        CreateUserRequest request = mock(CreateUserRequest.class);
        when(request.email()).thenReturn("test@email.com");
        when(request.password()).thenReturn("123");

        User user = UserTestFactory.createUser(null, "test@email.com");
        User saved = UserTestFactory.createUser(1L, "test@email.com");

        UserResponse response = mock(UserResponse.class);

        when(userMapper.toEntity(request)).thenReturn(user);
        when(repository.findByEmail("test@email.com")).thenReturn(Optional.empty());

        when(encoder.encode(anyString())).thenReturn("encoded");

        when(repository.save(user)).thenReturn(saved);
        when(userMapper.toResponse(saved)).thenReturn(response);

        UserResponse result = service.create(request);

        assertNotNull(result);

        verify(repository).findByEmail("test@email.com");
        verify(encoder).encode(anyString());
        verify(repository).save(user);
        verify(userMapper).toResponse(saved);
    }

    @Test
    void shouldThrowException_whenEmailAlreadyExists() {

        CreateUserRequest request = mock(CreateUserRequest.class);
        when(request.email()).thenReturn("test@email.com");

        User user = UserTestFactory.createUser(1L, "test@email.com");

        when(userMapper.toEntity(request)).thenReturn(user);

        when(repository.findByEmail("test@email.com"))
                .thenReturn(Optional.of(user));

        assertThrows(BusinessException.class,
                () -> service.create(request));

        verify(repository).findByEmail("test@email.com");
        verify(repository, never()).save(any());
    }

    @Test
    void shouldReturnAllUsers_whenUsersExist() {

        List<User> users = List.of(
                UserTestFactory.createUser(1L, "a@test.com"),
                UserTestFactory.createUser(2L, "b@test.com")
        );

        List<UserResponse> responses =
                List.of(mock(UserResponse.class), mock(UserResponse.class));

        when(repository.findAll()).thenReturn(users);
        when(userMapper.toResponseList(users)).thenReturn(responses);

        List<UserResponse> result = service.listAll();

        assertEquals(2, result.size());

        verify(repository).findAll();
        verify(userMapper).toResponseList(users);
    }

    @Test
    void shouldReturnUser_whenUserExists() {

        User user = UserTestFactory.createUser(1L, "test@email.com");
        UserResponse response = mock(UserResponse.class);

        when(repository.findById(1L)).thenReturn(Optional.of(user));
        when(userMapper.toResponse(user)).thenReturn(response);

        UserResponse result = service.find(1L);

        assertNotNull(result);

        verify(repository).findById(1L);
        verify(userMapper).toResponse(user);
    }

    @Test
    void shouldThrowException_whenUserNotFound_onFind() {

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.find(1L));

        verify(repository).findById(1L);
    }

    @Test
    void shouldUpdateUser_whenUserExists() {

        User user = UserTestFactory.createUser(1L, "test@email.com");
        UpdateUserRequest request = mock(UpdateUserRequest.class);
        UserResponse response = mock(UserResponse.class);

        when(repository.findById(1L)).thenReturn(Optional.of(user));

        when(repository.save(user)).thenReturn(user);

        when(userMapper.toResponse(user)).thenReturn(response);

        UserResponse result = service.update(1L, request);

        assertNotNull(result);

        verify(repository).findById(1L);
        verify(userMapper).updateUserFromRequest(request, user);
        verify(repository).save(user);
        verify(userMapper).toResponse(user);
    }

    @Test
    void shouldThrowException_whenUserNotFound_onUpdate() {

        UpdateUserRequest request = mock(UpdateUserRequest.class);

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.update(1L, request));

        verify(repository).findById(1L);
    }

    @Test
    void shouldDeleteUser_whenUserExists() {

        User user = UserTestFactory.createUser(1L, "test@email.com");

        when(repository.findById(1L)).thenReturn(Optional.of(user));

        service.delete(1L);

        verify(repository).findById(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void shouldThrowException_whenUserNotFound_onDelete() {

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.delete(1L));

        verify(repository).findById(1L);
        verify(repository, never()).deleteById(any());
    }

    @Test
    void shouldAddProject_whenUserExists() {

        User user = UserTestFactory.createUser(1L, "test@email.com");
        user.setProjects(new ArrayList<>());

        ExternalProjectRequest request = mock(ExternalProjectRequest.class);
        ExternalProject project = new ExternalProject();
        ExternalProjectResponse response = mock(ExternalProjectResponse.class);

        when(repository.findById(1L)).thenReturn(Optional.of(user));
        when(externalProjectMapper.toEntity(request)).thenReturn(project);
        when(externalProjectMapper.toResponse(project)).thenReturn(response);

        ExternalProjectResponse result = service.addProject(1L, request);

        assertNotNull(result);
        assertEquals(1, user.getProjects().size());

        verify(repository).findById(1L);
        verify(externalProjectMapper).toEntity(request);
    }

    @Test
    void shouldThrowException_whenUserNotFound_onAddProject() {
        ExternalProjectRequest request = mock(ExternalProjectRequest.class);

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.addProject(1L, request));

        verify(repository).findById(1L);
    }

    @Test
    void shouldListProjects_whenUserHasProjects() {
        User user = UserTestFactory.createUserWithProjects(1L, 1);

        when(repository.findById(1L)).thenReturn(Optional.of(user));

        List<ExternalProjectResponse> responses =
                List.of(mock(ExternalProjectResponse.class));

        when(externalProjectMapper.toResponseList(user.getProjects()))
                .thenReturn(responses);

        List<ExternalProjectResponse> result = service.listProjects(1L);

        assertEquals(1, result.size());

        verify(repository).findById(1L);
        verify(externalProjectMapper).toResponseList(user.getProjects());
    }

    @Test
    void shouldThrowException_whenUserNotFound_onListProjects() {

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.find(1L));

        verify(repository).findById(1L);
    }
}