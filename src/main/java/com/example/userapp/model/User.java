package com.example.userapp.model;

import com.example.userapp.exception.BusinessException;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "tb_user", uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_email", columnNames = "email")
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExternalProject> projects = new ArrayList<>();

    public User(Long id, String email, String password, String name, List<ExternalProject> projects) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
        this.projects = projects;
    }

    public User() {

    }

    public void addProject(ExternalProject project) {

        boolean exists = projects.stream()
                .anyMatch(p -> p.getId().equals(project.getId()));

        if (exists) {
            throw new BusinessException("Project already exists");
        }

        project.setUser(this);
        projects.add(project);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ExternalProject> getProjects() {
        return projects;
    }

    public void setProjects(List<ExternalProject> projects) {
        this.projects = projects;
    }
}