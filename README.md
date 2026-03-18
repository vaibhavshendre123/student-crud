# 🎓 Student Management REST API

A fully functional **Student Management System** built with **Spring Boot 3.2**, featuring JWT Authentication, CRUD operations, input validation, exception handling, and pagination.

---

## 🚀 Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Security | 6.x |
| MySQL | 8.x |
| JPA / Hibernate | 6.x |
| JWT (jjwt) | 0.11.5 |
| Lombok | 1.18.30 |
| Maven | 3.x |

---

## ✨ Features

- ✅ Student CRUD Operations (Create, Read, Update, Delete)
- ✅ JWT Authentication (Register & Login)
- ✅ Route Protection (All student APIs secured)
- ✅ Input Validation (`@NotBlank`, `@Email`, `@Min`, `@Max`)
- ✅ Global Exception Handling
- ✅ Pagination & Sorting
- ✅ MySQL Database Integration

---

## 📁 Project Structure

```
src/main/java/com/example/studentcrud/
├── controller/
│   ├── StudentController.java
│   └── AuthController.java
├── service/
│   ├── StudentService.java
│   ├── StudentServiceImpl.java
│   └── CustomUserDetailsService.java
├── repository/
│   ├── StudentRepository.java
│   └── UserRepository.java
├── model/
│   ├── Student.java
│   └── User.java
├── security/
│   ├── JwtUtil.java
│   ├── JwtFilter.java
│   └── SecurityConfig.java
├── dto/
│   ├── AuthRequest.java
│   └── AuthResponse.java
├── exception/
│   ├── StudentNotFoundException.java
│   └── GlobalExceptionHandler.java
└── StudentCrudApplication.java
```

---

## ⚙️ Setup & Installation

### Prerequisites
- Java 17 installed
- MySQL installed and running
- Maven installed
- IntelliJ IDEA or any Java IDE

### Step 1 — Clone the repository
```bash
git clone https://github.com/your-username/student-crud.git
cd student-crud
```

### Step 2 — Create MySQL Database
```sql
CREATE DATABASE studentdb;
```

### Step 3 — Configure `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437
jwt.expiration=86400000
```

### Step 4 — Run the application
```bash
mvn spring-boot:run
```
The app will start at `http://localhost:8080`

---

## 🔐 Authentication APIs

### Register
```
POST /api/auth/register
```
Request Body:
```json
{
    "name": "Vaibhav",
    "email": "vaibhav@gmail.com",
    "password": "123456"
}
```
Response:
```
User registered successfully
```

### Login
```
POST /api/auth/login
```
Request Body:
```json
{
    "email": "vaibhav@gmail.com",
    "password": "123456"
}
```
Response:
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## 👨‍🎓 Student APIs

> All student APIs require **Bearer Token** in Authorization header.
>
> `Authorization: Bearer <your_token>`

### Create Student
```
POST /api/students
```
Request Body:
```json
{
    "name": "Shreyash",
    "email": "shreyash@gmail.com",
    "course": "Data Science",
    "age": 20
}
```

### Get All Students
```
GET /api/students
```

### Get Student by ID
```
GET /api/students/{id}
```

### Update Student
```
PUT /api/students/{id}
```
Request Body:
```json
{
    "name": "Shreyash Kumar",
    "email": "shreyash@gmail.com",
    "course": "Machine Learning",
    "age": 21
}
```

### Delete Student
```
DELETE /api/students/{id}
```
Response:
```
Student deleted successfully
```

### Get Students with Pagination
```
GET /api/students/paginated?page=0&size=5&sortBy=id
```

| Param | Default | Description |
|---|---|---|
| `page` | 0 | Page number (starts from 0) |
| `size` | 5 | Number of records per page |
| `sortBy` | id | Sort by field name |

Response:
```json
{
    "content": [...],
    "totalElements": 10,
    "totalPages": 2,
    "first": true,
    "last": false
}
```

---

## 📋 API Summary

| Method | Endpoint | Auth Required | Description |
|---|---|---|---|
| POST | `/api/auth/register` | ❌ | Register new user |
| POST | `/api/auth/login` | ❌ | Login and get token |
| GET | `/api/students` | ✅ | Get all students |
| GET | `/api/students/{id}` | ✅ | Get student by ID |
| POST | `/api/students` | ✅ | Create student |
| PUT | `/api/students/{id}` | ✅ | Update student |
| DELETE | `/api/students/{id}` | ✅ | Delete student |
| GET | `/api/students/paginated` | ✅ | Get paginated students |

---

## 🛡️ How JWT Works in this Project

```
1. User registers → saved to DB with encrypted password
2. User logs in → server verifies credentials
3. Server returns JWT Token (valid for 24 hours)
4. User sends token in every request header
5. JwtFilter validates token → allows or blocks request
```

---

## ❗ Error Responses

### Validation Error (400)
```json
{
    "name": "Name is required",
    "email": "Enter a valid email"
}
```

### Not Found Error (404)
```json
{
    "error": "Student not found with id: 5"
}
```

### Unauthorized (403)
```json
{
    "error": "Access Denied - Invalid or missing token"
}
```

---

## 👨‍💻 Author

**Vaibhav**
- GitHub: [@vaibhavshendre123](https://github.com/vaibhavshendre123)
---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).