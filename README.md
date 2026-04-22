# user-project-api

This project is a Spring Boot RESTful API designed to manage users and their external projects. 

---

# Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Spring Security (Basic Auth)
- Spring Data JPA
- MySQL
- JUnit 5 + Mockito
- Docker & Docker Compose
- Swagger / OpenAPI
- Actuator (Metrics & Monitoring)

---

# Features

## Core Features 

- Basic Authentication (HTTP Basic)
- Create a new user
- Retrieve user by ID
- List all users
- Delete a user
- Add external project to a user
- Retrieve user external projects
- Unit tests for controller and service layers
- Dockerized application

---

## Additional Features 

- Update user information
- Structured logging
- Application metrics via Spring Actuator
- Docker Compose with MySQL integration
- API documentation with Swagger

---

# API Design

The API follows RESTful conventions:

| Method | Endpoint | Description |
|------|----------|-------------|
| POST | `/api/users` | Create a user |
| GET | `/api/users/{id}` | Get user by ID |
| GET | `/api/users` | List all users |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |
| POST | `/api/users/{id}/projects` | Add project to user |
| GET | `/api/users/{id}/projects` | List user projects |

---

# API Documentation

Swagger UI available at:

- `/swagger-ui.html`

# Security

- HTTP Basic Authentication is enabled
- User credentials are stored securely using BCrypt
- Default admin user is created on startup:
- email: admin@email.com
- password: 123456

---

# Database

## Schema

```sql
CREATE TABLE tb_user (
    id BIGINT NOT NULL,
    email VARCHAR(200) NOT NULL,
    password VARCHAR(129) NOT NULL,
    name VARCHAR(120),
    PRIMARY KEY (id)
);

CREATE TABLE tb_user_external_project (
    id VARCHAR(200) NOT NULL,
    user_id BIGINT NOT NULL,
    name VARCHAR(120) NOT NULL,
    PRIMARY KEY (id, user_id)
); 
```
- Uses MySQL 8
Initialized automatically via Docker

---

# Running with Docker
## Build and Start
```
docker-compose up --build
```
## Services

- App: `http://localhost:8080`
- MySQL: `localhost:3306`

---

# Testing

## Unit Tests

- Controller tests using MockMvc
- Service tests using Mockito
- Security layer tested via custom configuration

## Run tests:
```
mvn test
```
---

#Logging & Monitoring
## Logging

Configured using Spring Boot logging:

- Application: DEBUG
- Security: DEBUG
- Hibernate SQL: DEBUG

---

# Metrics

Spring Boot Actuator enabled

## Endpoints:
`/actuator/health`

`/actuator/metrics`