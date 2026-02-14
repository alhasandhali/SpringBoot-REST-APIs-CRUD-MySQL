# Spring CRUD REST APIs

This repository contains a simple Spring Boot application that provides a CRUD (Create, Read, Update, Delete) RESTful API for managing `Student` entities. The service uses Spring Data JPA for persistence and connects to a MySQL database. It is intended as a learning or starter project for building RESTful services with Spring Boot.

---

## 🧩 Project Overview

- **Entity**: `Student` with fields such as ID, name, email, phone, program, batch, password and date of birth.
- **Layers**:
  - `Controller`: Handles HTTP requests (`StudentController`).
  - `Service`: Business logic (`StudentService` and `StudentServiceImpl`).
  - `Repository`: JPA repository `StudentRepository` extending `JpaRepository`.
- **Persistence**: Uses Spring Data JPA with an underlying MySQL database.
- **Build Tool**: Maven.
- **Java Version**: 17 (configured in `pom.xml`).

---

## ⚙️ Technologies Used

- Java 17
- Spring Boot 4.0.2
- Spring Data JPA
- Spring Web MVC
- MySQL (Connector/J)
- Lombok (for boilerplate reduction)
- Maven
- JUnit 5 (basic context load test)

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed on your machine:

1. **Java 17 JDK** – set `JAVA_HOME` accordingly.
2. **Maven 3.x** – available in your `PATH`.
3. **MySQL Server** – running locally or accessible remotely.
4. **Git** (optional) for cloning repository.

---

## 🛠 Installation & Setup

1. **Clone the repository**:

   ```bash
   git clone https://your-repo-url.git
   cd Spring-CRUD-REST-APIs
   ```

2. **Configure the database**:
   - Create a database called `practice` (or change the name in configuration).
   ```sql
   CREATE DATABASE practice;
   ```

   - Update `src/main/resources/application.properties` with your MySQL credentials:
     ```properties
     spring.datasource.url=jdbc:mysql://localhost/practice
     spring.datasource.username=<your-username>
     spring.datasource.password=<your-password>
     ```
   - The application uses `spring.jpa.hibernate.ddl-auto=update` to auto-create/update tables.
3. **Build the project**:

   ```bash
   mvn clean package
   ```

4. **Run the application**:

   ```bash
   mvn spring-boot:run
   ```

   or run the generated jar:

   ```bash
   java -jar target/Spring-CRUD-REST-APIs-0.0.1-SNAPSHOT.jar
   ```

   By default the server listens on port `8081` (configurable in `application.properties`).

---

## 🚀 API Endpoints

All endpoints are prefixed with `/api/student`.

| Method | Endpoint            | Description                     | Request Body                   |
| ------ | ------------------- | ------------------------------- | ------------------------------ |
| POST   | `/api/student`      | Create a new student            | JSON representation of student |
| GET    | `/api/student`      | Retrieve all students           | —                              |
| GET    | `/api/student/{id}` | Retrieve a single student by ID | —                              |
| PUT    | `/api/student/{id}` | Update a student by ID          | JSON with updated fields       |
| DELETE | `/api/student/{id}` | Delete a student by ID          | —                              |

**Example JSON**

```json
{
  "studentID": "S123",
  "studentName": "John Doe",
  "studentEmail": "john@example.com",
  "studentPhone": "1234567890",
  "program": "Computer Science",
  "batch": 2025,
  "password": "secret",
  "dob": "2000-01-01"
}
```

You can use `curl` or Postman to interact with the endpoints.

---

## 🧪 Testing

A basic context load test is provided in `src/test/java/com/spring/rest/api/SpringCrudRestApIsApplicationTests.java`.

To run tests:

```bash
mvn test
```

---

## ⚠️ Notes & Limitations

- `findStudentByName` and `findStudentByEmail` methods are defined in the service interface but currently return empty lists (not implemented).
- Security (authentication/authorization) is not implemented.
- Passwords are stored in plain text; for production use, integrate hashing.
- No validation or exception handling is added to controller/service layers.

---

## 📄 License

This project is provided as-is for learning and demonstration purposes. Modify and use freely.

---

Feel free to enhance the application by adding more features such as search endpoints, DTOs, validation, exception handling, and security.

Happy coding! 🧑‍💻🌱
