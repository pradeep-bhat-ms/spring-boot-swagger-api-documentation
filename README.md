# Spring Boot Swagger API Documentation

## Project Description

This project demonstrates the integration of Swagger (OpenAPI) with Spring Boot REST APIs.

Swagger provides interactive API documentation and allows developers to test REST endpoints directly from the browser.

---

## Features

* Spring Boot REST API
* Swagger UI Integration
* OpenAPI Documentation
* Employee Management API
* Spring Data JPA Integration
* MySQL Database Connectivity

---

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* Swagger OpenAPI
* MySQL
* Maven
* Eclipse IDE

---

## Concepts Used

* REST API Development
* Swagger Documentation
* OpenAPI Specification
* Spring Boot Annotations
* Repository Pattern
* Dependency Injection
* JPA Repository

---

## Project Structure

src/main/java

├── com.example.SpringBootSwagger

│   ├── Controller

│   │   └── empController.java

│   ├── Repository

│   │   └── emplyoeeRepository.java

│   ├── Entity

│   │   └── employee.java

│   └── SpringBootSwaggerApplication.java

---

## API Endpoint

### Save Employee

POST

```http
/emp
```

Request Body:

```json
{
  "name": "Pradeep",
  "salary": 50000
}
```

---

## Swagger UI

After running the application, access Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Sample Output

Employee data can be added directly from Swagger UI or Postman.

---

## Learning Outcomes

* Swagger Integration in Spring Boot
* API Documentation
* OpenAPI Specification
* REST API Testing
* Spring Data JPA Usage

---

## Future Enhancements

* Complete CRUD Operations
* Validation API
* Exception Handling
* Spring Security Integration
* JWT Authentication
* Advanced Swagger Customization

---

## Author

Pradeep Bhat

MCA Graduate | Java Full Stack Developer
