# 🔐 SecureGate – JWT-Based Secure REST API System

SecureGate is a Spring Boot–based backend application that demonstrates **secure REST API development** using **JWT authentication** and **role-based authorization**. The project is designed to follow **industry best practices** and provides a strong foundation for building secure and scalable backend systems.

---

## 🚀 Features

- User Registration and Login
- JWT-based Authentication (Stateless Security)
- Role-Based Authorization (ADMIN / USER)
- Secure REST APIs using Spring Security
- Password encryption using BCrypt
- Exception handling and validations
- Swagger UI for API documentation
- MySQL database integration
- Clean layered architecture (Controller–Service–Repository)

---

## 🛠️ Tech Stack

- **Backend:** Spring Boot
- **Security:** Spring Security, JWT
- **Database:** MySQL
- **ORM:** Spring Data JPA (Hibernate)
- **Build Tool:** Maven
- **API Documentation:** Swagger (OpenAPI)
- **Testing Tools:** Postman, Swagger UI

---

## 🏗️ Project Architecture
Controller
↓
Service
↓
Repository
↓
MySQL Database

## 🔑 Authentication Flow (JWT)

1. User registers using `/auth/register`
2. User logs in using `/auth/login`
3. Server generates a JWT token
4. Client sends JWT token in `Authorization` header
5. Secured APIs validate JWT and user roles

   
---

## 📌 API Endpoints

### 🔓 Public APIs
- `POST /auth/register` – Register a new user
- `POST /auth/login` – Login and get JWT token

### 🔐 Secured APIs
- `/admin/**` – Accessible only by ADMIN role
- `/user/**` – Accessible only by USER role

---

## 🧪 Testing the Application

### ▶ Using Swagger UI
http://localhost:8080/swagger-ui.html

### ▶ Using Postman
1. Login to get JWT token
2. Add header:
Authorization: Bearer <TOKEN>
3. Access secured APIs

---

## ⚙️ Configuration

### application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/securegate
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=your_secret_key
jwt.expiration=3600000

🧠 Learning Outcomes

Implemented JWT-based authentication
Secured REST APIs using Spring Security
Understood stateless authentication
Implemented role-based access control
Built real-world backend architecture

🚀 Future Enhancements

Refresh Token Implementation
Logout with JWT Blacklisting
Dockerization
API Rate Limiting
Integration with API Gateway

👩‍💻 Author

Chandrika Pise
MCA Student | Backend Developer | Spring Boot Enthusiast

