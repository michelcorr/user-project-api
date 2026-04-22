package com.example.userapp.factory;

public class UserRequestFactory {

    public static String validCreateUserJson() {
        return """
        {
          "email": "test@email.com",
          "password": "123456",
          "name": "John"
        }
        """;
    }

    public static String validProjectJson() {
        return """
        {
          "id": "project-001",
          "name": "Project A"
        }
        """;
    }
}