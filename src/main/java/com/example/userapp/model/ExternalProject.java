package com.example.userapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_user_external_project")
public class ExternalProject {

    @Id
    private String id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public ExternalProject() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
