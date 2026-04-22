package com.example.userapp.model;

import com.example.userapp.exception.BusinessException;
import com.example.userapp.factory.UserTestFactory;
import com.example.userapp.factory.ExternalProjectTestFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldAddProjectSuccessfully_whenProjectDoesNotExist() {

        User user = UserTestFactory.createUser(1L, "test@email.com");
        ExternalProject project = ExternalProjectTestFactory.createProject("p1", "project 1");

        user.addProject(project);

        assertEquals(1, user.getProjects().size());
        assertEquals(user, project.getUser());
        assertEquals("p1", user.getProjects().get(0).getId());
    }

    @Test
    void shouldThrowException_whenProjectAlreadyExists() {

        User user = UserTestFactory.createUser(1L, "test@email.com");

        ExternalProject project1 = ExternalProjectTestFactory.createProject("p1", "project 1");
        ExternalProject project2 = ExternalProjectTestFactory.createProject("p1", "project 2");

        user.addProject(project1);


        BusinessException ex = assertThrows(
                BusinessException.class,
                () -> user.addProject(project2)
        );

        assertEquals("Project already exists", ex.getMessage());
        assertEquals(1, user.getProjects().size());
    }

    @Test
    void shouldSetUserReference_whenAddingProject() {

        User user = UserTestFactory.createEmptyUser(1L, "test@email.com");
        ExternalProject project = ExternalProjectTestFactory.createProject("p1", "project 1");

        user.addProject(project);

        assertSame(user, project.getUser());
    }

    @Test
    void shouldAllowMultipleDifferentProjects() {

        User user = UserTestFactory.createEmptyUser(1L, "test@email.com");

        ExternalProject p1 = ExternalProjectTestFactory.createProject("p1", "project 1");
        ExternalProject p2 = ExternalProjectTestFactory.createProject("p2", "project 2");

        user.addProject(p1);
        user.addProject(p2);

        assertEquals(2, user.getProjects().size());
    }

    @Test
    void shouldInitializeProjectsAsEmptyList_byDefaultConstructor() {

        User user = new User();

        assertNotNull(user.getProjects());
        assertTrue(user.getProjects().isEmpty());
    }

    @Test
    void shouldCreateUserWithMultipleProjects_usingFactory() {

        User user = UserTestFactory.createUserWithProjectIds(
                1L,
                "test@email.com",
                "p1", "p2", "p3"
        );

        assertEquals(3, user.getProjects().size());
    }
}
