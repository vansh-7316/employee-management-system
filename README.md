# Employee Management System Backend

A secure and scalable Employee Management System Backend built using Spring Boot.
This project provides REST APIs for managing employee records with JWT Authentication, Spring Security, Pagination, Sorting, Validation, and MySQL integration.

---

## Features

- Employee CRUD Operations
- JWT Authentication
- Spring Security
- Role-Based Authorization
- MySQL Database
- RESTful APIs
- Pagination
- Sorting
- Request Validation
- Global Exception Handling
- DTO Pattern
- ModelMapper Integration

---

## Tech Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT
- MySQL
- Maven
- Postman

---

## Project Structure

```
src
├── controller
├── dto
├── entity
├── exception
├── mapper
├── repository
├── security
├── service
└── resources
```

---

## Authentication APIs

### Register User

```
POST /api/auth/register
```

### Login User

```
POST /api/auth/login
```

Returns JWT Token.

---

## Employee APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/employees | Add Employee |
| GET | /api/employees | Get All Employees |
| GET | /api/employees/{id} | Get Employee By Id |
| PUT | /api/employees/{id} | Update Employee |
| DELETE | /api/employees/{id} | Delete Employee |

---

## Pagination

```
GET /api/employees?page=0&size=10
```

---

## Sorting

```
GET /api/employees?page=0&size=10&sortBy=firstName&sortDir=asc
```

---

## Security

This project uses:

- JWT Authentication
- Spring Security
- Bearer Token Authorization

Every Employee API requires a valid JWT Token.

---

## Database

Database: MySQL

Configure database credentials inside:

```
application.properties
```

---

## How to Run

Clone the repository

```
git clone https://github.com/vansh-7316/employee-management-system.git
```

Go to project

```
cd employee-management-system
```

Run the application

```
mvn spring-boot:run
```

Application runs on

```
http://localhost:8080
```

---

## API Testing

Use Postman for testing all APIs.

---

## Future Improvements

- React Frontend
- Docker Support
- Swagger Documentation
- Unit Testing
- Deployment on Render
- CI/CD Pipeline

---

## Author

**Vanshdeep Singh**

GitHub:
https://github.com/vansh-7316
