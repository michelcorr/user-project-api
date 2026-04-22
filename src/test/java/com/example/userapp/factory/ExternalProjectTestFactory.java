package com.example.userapp.factory;

import com.example.userapp.model.ExternalProject;

public class ExternalProjectTestFactory {

    public static ExternalProject createProject(String id, String name) {
        ExternalProject externalProject = new ExternalProject();
        externalProject.setId(id);
        externalProject.setName(name);
        return externalProject;
    }
}
