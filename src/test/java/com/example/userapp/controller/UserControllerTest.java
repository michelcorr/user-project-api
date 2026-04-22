package com.example.userapp.controller;

import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.controller.dto.response.UserResponse;
import com.example.userapp.exception.NotFoundException;
import com.example.userapp.factory.UserRequestFactory;
import com.example.userapp.service.UserService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @TestConfiguration
    static class TestSecurityConfig {

        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                    .build();
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService service;

    @Test
    void shouldCreateUser_whenValidRequest() throws Exception {

        UserResponse response = mock(UserResponse.class);
        when(response.id()).thenReturn(1L);

        when(service.create(any())).thenReturn(response);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(UserRequestFactory.validCreateUserJson()))
                .andExpect(status().isCreated());

        verify(service).create(any());
    }

    @Test
    void shouldReturnUser_whenUserExists() throws Exception {

        UserResponse response = mock(UserResponse.class);
        when(response.id()).thenReturn(1L);

        when(service.find(1L)).thenReturn(response);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk());

        verify(service).find(1L);
    }

    @Test
    void shouldReturnNotFound_whenUserDoesNotExist() throws Exception {

        when(service.find(1L))
                .thenThrow(new NotFoundException("User not found"));

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isNotFound());

        verify(service).find(1L);
    }

    @Test
    void shouldDeleteUser_whenUserExists() throws Exception {

        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }

    @Test
    void shouldReturnNotFound_whenDeletingNonExistingUser() throws Exception {

        doThrow(new NotFoundException("User not found"))
                .when(service).delete(1L);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNotFound());

        verify(service).delete(1L);
    }

    @Test
    void shouldAddProject_whenUserExists() throws Exception {

        ExternalProjectResponse response = mock(ExternalProjectResponse.class);
        when(response.id()).thenReturn("p1");

        when(service.addProject(eq(1L), any())).thenReturn(response);

        mockMvc.perform(post("/api/users/1/projects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(UserRequestFactory.validProjectJson()))
                .andExpect(status().isCreated());

        verify(service).addProject(eq(1L), any());
    }

    @Test
    void shouldReturnNotFound_whenAddingProjectToNonExistingUser() throws Exception {

        when(service.addProject(eq(1L), any()))
                .thenThrow(new NotFoundException("User not found"));

        mockMvc.perform(post("/api/users/1/projects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(UserRequestFactory.validProjectJson()))
                .andExpect(status().isNotFound());

        verify(service).addProject(eq(1L), any());
    }

    @Test
    void shouldListProjects_whenUserHasProjects() throws Exception {

        ExternalProjectResponse response = mock(ExternalProjectResponse.class);
        when(response.id()).thenReturn("p1");

        when(service.listProjects(1L)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/users/1/projects"))
                .andExpect(status().isOk());

        verify(service).listProjects(1L);
    }

    @Test
    void shouldReturnEmptyList_whenUserHasNoProjects() throws Exception {

        when(service.listProjects(1L)).thenReturn(List.of());

        mockMvc.perform(get("/api/users/1/projects"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(service).listProjects(1L);
    }
}