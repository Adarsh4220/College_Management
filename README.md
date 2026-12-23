<div align="center">

# 🎓 College Management System

### Enterprise-Style REST API Backend

A Spring Boot application for managing college resources,
academic relationships and secure REST APIs.

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.1-6DB33F?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=for-the-badge&logo=postgresql)
![JWT](https://img.shields.io/badge/JWT-Authentication-black?style=for-the-badge&logo=jsonwebtokens)
![Hibernate](https://img.shields.io/badge/Hibernate-ORM-59666C?style=for-the-badge&logo=hibernate)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=for-the-badge&logo=swagger)
![Postman](https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=for-the-badge&logo=postman)

---

[Features](#features) •
[Architecture](#architecture) •
[Database](#database-design) •
[Security](#authentication) •
[Performance](#performance) •
[Installation](#installation) •
[Author](#author)

</div>

---

## Overview

College Management System is a RESTful backend application
designed to manage students, departments, teachers, courses,
mentors, and student enrollments.

The project focuses on practical backend development concepts
including database relationships, layered architecture,
JWT authentication, exception handling, DTO mapping, and
Hibernate query optimization.

<a id="features"></a>

## 🚀 Features

<details open>
<summary><b>🎓 College Management</b></summary>

<br>

- [x] Student CRUD Operations
- [x] Department CRUD Operations
- [x] Teacher Management
- [x] Course Management
- [x] Mentor Management
- [x] Student Course Enrollment
- [x] Remove Enrolled Courses
- [x] Retrieve Students by Department

</details>

<details>
<summary><b>🔐 Security and Authentication</b></summary>

<br>

- [x] JWT Token Generation
- [x] JWT Token Validation
- [x] Spring Security
- [x] In-Memory Authentication
- [x] BCrypt Password Hashing
- [x] Stateless Authentication
- [x] Protected REST APIs

</details>

<details>
<summary><b>⚡ Performance Optimization</b></summary>

<br>

- [x] JPQL JOIN FETCH
- [x] N+1 Query Optimization
- [x] Lazy Loading
- [x] Hibernate Query Analysis
- [x] Transaction Management
- [x] DTO-Based Responses

</details>

<details>
<summary><b>🛠️ Software Engineering Practices</b></summary>

<br>

- [x] Layered Architecture
- [x] Service Interfaces
- [x] Service Implementations
- [x] Request and Response DTOs
- [x] Manual Entity Mapping
- [x] Global Exception Handling
- [x] Jakarta Bean Validation
- [x] ResponseEntity
- [x] Swagger Integration

</details>

---

<a id="architecture"></a>

## 🏗️ System Architecture

```mermaid
flowchart TD
    A["Client / Postman"] --> B["Spring Security"]
    B --> C["Controller Layer"]
    C --> D["Service Interface"]
    D --> E["Service Implementation"]
    E --> F["Repository Layer"]
    E --> G["Mapper Layer"]
    G --> H["Request / Response DTOs"]
    F --> I["JPA / Hibernate"]
    I --> J[("PostgreSQL Database")]
    C -.-> K["Global Exception Handler"]

    style A fill:#2563eb,color:#fff
    style B fill:#dc2626,color:#fff
    style C fill:#0891b2,color:#fff
    style D fill:#7c3aed,color:#fff
    style E fill:#7c3aed,color:#fff
    style F fill:#059669,color:#fff
    style G fill:#d97706,color:#fff
    style H fill:#d97706,color:#fff
    style I fill:#475569,color:#fff
    style J fill:#336791,color:#fff
    style K fill:#be123c,color:#fff
```

<details>
<summary><b>📁 Click to View Project Structure</b></summary>

<br>

```text
college-management/
│
├── src/main/java/com/clg/
│   ├── config/
│   ├── controller/
│   ├── dto/
│   │   ├── request/
│   │   └── response/
│   ├── entity/
│   ├── repository/
│   ├── mapper/
│   ├── service/
│   │   └── impl/
│   ├── exception/
│   └── security/
│
├── src/main/resources/
│   └── application.properties
│
├── pom.xml
└── README.md
```

</details>

---

<a id="database-design"></a>

## 🗄️ Database Design

```mermaid
erDiagram
    DEPARTMENT ||--o{ STUDENT_DETAILS : contains
    DEPARTMENT ||--o{ TEACHER : employs
    DEPARTMENT ||--o{ COURSE : offers
    TEACHER ||--o| MENTOR : serves_as
    MENTOR o|--o{ STUDENT_DETAILS : guides
    STUDENT_DETAILS ||--o{ STUDENT_COURSES : enrolls
    COURSE ||--o{ STUDENT_COURSES : includes
```

<details>
<summary><b>📋 View Database Entities</b></summary>

<br>

| Entity | Purpose |
|--------|---------|
| BaseEntity | Shared ID and audit timestamps |
| StudentDetails | Student information |
| Department | Academic departments |
| Course | Course information |
| Teacher | Faculty information |
| Mentor | Mentoring assignments |
| Student_Courses | Student-course join table |

</details>

<details>
<summary><b>🔗 View Entity Relationships</b></summary>

<br>

| Relationship | Mapping |
|--------------|---------|
| Department → Student | One-to-Many |
| Department → Teacher | One-to-Many |
| Department → Course | One-to-Many |
| Student ↔ Course | Many-to-Many |
| Teacher ↔ Mentor | One-to-One |
| Mentor → Student | One-to-Many |

### JPA Annotations

- `@Entity`
- `@MappedSuperclass`
- `@OneToOne`
- `@OneToMany`
- `@ManyToOne`
- `@ManyToMany`
- `@JoinColumn`
- `@JoinTable`

</details>

---

<a id="authentication"></a>

## 🔐 JWT Authentication

```mermaid
sequenceDiagram
    participant U as Client
    participant A as Auth Controller
    participant M as Authentication Manager
    participant I as InMemory User Details
    participant J as JWT Service
    participant S as Security Filter
    participant C as College API

    U->>A: Username and Password
    A->>M: Authenticate
    M->>I: Verify Credentials
    I-->>M: Valid User
    M-->>A: Authentication Successful
    A->>J: Generate JWT
    J-->>A: Signed JWT
    A-->>U: Login Response
    U->>S: Request with Bearer Token
    S->>S: Validate JWT
    S->>C: Forward Authenticated Request
    C-->>U: API Response
```

<details>
<summary><b>🔑 View Login API</b></summary>

<br>

**Endpoint:** `POST /api/auth/login`

### Request

```json
{
    "username": "your-username",
    "password": "your-password"
}
```

### Response

```json
{
    "token": "your-jwt-token"
}
```

### Authorization Header

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

</details>

<details>
<summary><b>🛡️ View Security Configuration</b></summary>

<br>

```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers(
        "/api/auth/login",
        "/swagger-ui.html",
        "/swagger-ui/**",
        "/v3/api-docs/**"
    ).permitAll()
    .anyRequest().authenticated()
)
```

Authentication is implemented using:

- InMemoryUserDetailsManager
- AuthenticationManager
- DaoAuthenticationProvider
- BCryptPasswordEncoder
- JwtEncoder
- JwtDecoder
- SecurityFilterChain

</details>

---

<a id="performance"></a>

## ⚡ N+1 Query Optimization

### Without JOIN FETCH

```mermaid
flowchart LR
    A[Application] --> B[Fetch Students]
    B --> C[(Database)]
    A --> D[Fetch Department 1]
    A --> E[Fetch Department 2]
    A --> F[Fetch Department N]
    D --> C
    E --> C
    F --> C
```

### With JOIN FETCH

```mermaid
flowchart LR
    A[Application] --> B[Single Fetch Join Query]
    B --> C[(Database)]
    C --> D[Students and Departments]
```

<details>
<summary><b>🚀 View Optimized JPQL Query</b></summary>

<br>

```java
@Query("""
    SELECT s FROM StudentDetails s
    JOIN FETCH s.department
    """)
List<StudentDetails> findAllWithDepartment();
```

### Benefits

- Reduces unnecessary SQL queries.
- Helps resolve N+1 query problems.
- Improves database access efficiency.
- Retrieves related entities together.

</details>

---

## 📦 DTO Mapping

```mermaid
flowchart LR
    A[JSON Request] --> B[Request DTO]
    B --> C[Mapper]
    C --> D[Entity]
    D --> E[(Database)]
    E --> F[Entity]
    F --> G[Mapper]
    G --> H[Response DTO]
    H --> I[JSON Response]
```

<details>
<summary><b>Why use separate Request and Response DTOs?</b></summary>

<br>

- Prevent direct exposure of database entities.
- Control incoming and outgoing API data.
- Improve request validation.
- Avoid circular JSON serialization.
- Maintain separation between the API and persistence layers.

</details>

---

## ⚠️ Global Exception Handling

<details open>
<summary><b>View Supported HTTP Status Codes</b></summary>

<br>

| Status | Description |
|--------|-------------|
| 🟢 200 | OK |
| 🟢 201 | Created |
| 🟢 204 | No Content |
| 🔴 400 | Bad Request |
| 🔴 401 | Unauthorized |
| 🔴 403 | Forbidden |
| 🔴 404 | Not Found |
| 🔴 409 | Conflict |
| 🔴 500 | Internal Server Error |

</details>

<details>
<summary><b>View Custom Exceptions</b></summary>

<br>

- `ResourceNotFoundException`
- `ResourceAlreadyExistsException`
- `ResourceConflictException`
- `BadRequestException`
- `GlobalExceptionHandler`

</details>

---

## 📡 API Modules

| Module | Functionality |
|--------|---------------|
| 🔐 Authentication | Login and JWT Generation |
| 🎓 Student | Student CRUD Operations |
| 🏢 Department | Department Management |
| 📚 Course | Course Management |
| 👨‍🏫 Teacher | Teacher Management |
| 👥 Mentor | Student Mentoring |
| 📝 Enrollment | Enroll and Remove Courses |

Consult controller mappings or the generated OpenAPI
definition for exact endpoint paths.

---

<a id="installation"></a>

## ⚙️ Installation and Setup

<details>
<summary><b>Step 1 — Prerequisites</b></summary>

<br>

- Java 17
- Maven
- PostgreSQL
- IntelliJ IDEA or another Java IDE
- Postman

</details>

<details>
<summary><b>Step 2 — Clone Repository</b></summary>

<br>

```bash
git clone <repository-url>
```

</details>

<details>
<summary><b>Step 3 — Create Database</b></summary>

<br>

```sql
CREATE DATABASE clg;
```

</details>

<details>
<summary><b>Step 4 — Configure Application</b></summary>

<br>

```properties
spring.application.name=collegeManagment
server.port=8082

spring.datasource.url=jdbc:postgresql://localhost:5432/clg
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.jpa.properties.hibernate.format_sql=true

springdoc.api-docs.enabled=true
springdoc.swagger-ui.enabled=true
```

Configure the database password as an environment variable
and set your local in-memory login credentials.

Never commit real passwords or JWT signing secrets.

</details>

<details>
<summary><b>Step 5 — Run Application</b></summary>

<br>

```bash
mvn clean spring-boot:run
```

Application URL:

`http://localhost:8082`

</details>

---

## 📖 API Documentation

<div align="center">

[![Swagger UI](https://img.shields.io/badge/Open-Swagger_UI-85EA2D?style=for-the-badge&logo=swagger)](http://localhost:8082/swagger-ui/index.html)

[![OpenAPI JSON](https://img.shields.io/badge/Open-API_Documentation-blue?style=for-the-badge)](http://localhost:8082/v3/api-docs)

</div>

> These links require the Spring Boot application to be running
> locally and the Swagger configuration to be working.

---

## 🔮 Future Enhancements

- [ ] Redis Caching
- [ ] Advanced Pagination and Sorting
- [ ] Database Migrations using Flyway
- [ ] Unit and Integration Testing
- [ ] Docker Containerization
- [ ] CI/CD Pipeline
- [ ] React Frontend
- [ ] Cloud Deployment

---

<a id="author"></a>

## 👨‍💻 Author

<div align="center">

### Adarsh Khot

**Java Backend Developer**

Java • Spring Boot • PostgreSQL • REST APIs • Microservices

[![GitHub](https://img.shields.io/badge/GitHub-Adarsh4220-181717?style=for-the-badge&logo=github)](https://github.com/Adarsh4220)

---

⭐ If you find this project useful, consider giving it a star!

[⬆ Back to Top](#)

</div>
