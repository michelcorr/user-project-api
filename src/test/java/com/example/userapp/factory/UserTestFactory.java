package com.example.userapp.factory;

import com.example.userapp.model.ExternalProject;
import com.example.userapp.model.User;

import java.util.ArrayList;
import java.util.List;

import static com.example.userapp.factory.ExternalProjectTestFactory.createProject;

public class UserTestFactory {

    public static User createUser(Long id, String email) {
        User user = new User();
        user.setId(id);
        user.setEmail(email);
        user.setPassword("encoded");
        user.setProjects(new ArrayList<>());
        return user;
    }

    public static User createUserWithProjects(Long id, int projectCount) {
        User user = createUser(id, "test@email.com");

        List<ExternalProject> projects = new ArrayList<>();

        for (int i = 0; i < projectCount; i++) {
            ExternalProject project = new ExternalProject();
            project.setId("p" + i);
            project.setUser(user);
            projects.add(project);
        }

        user.setProjects(projects);
        return user;
    }

    public static User createEmptyUser(Long id, String email) {
        User user = createUser(id, email);
        user.setProjects(new ArrayList<>());
        return user;
    }

    public static User createUserWithProjectIds(Long id, String email, String... projectIds) {
        User user = createEmptyUser(id, email);

        for (String projectId : projectIds) {
            ExternalProject project = createProject(projectId, projectId);
            user.addProject(project);
        }

        return user;
    }

}