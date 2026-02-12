Job Portal Backend Application
A secure, RESTful backend application built using Spring Boot and MySQL, designed to manage users and authentication for a job portal system. The project implements JWT-based authentication, BCrypt password hashing, and full CRUD operations, following clean backend architecture practices.

🚀Features

User Registration & Login

JWT Authentication & Authorization

Secure REST APIs

Full CRUD Operations (Create, Read, Update, Delete)

MySQL Database Integration

Layered Architecture (Controller, Service, Repository)

Tested using Postman

🛠 Tech Stack

Backend: Java, Spring Boot

Security: Spring Security, JWT, BCrypt

Database: MySQL

ORM: Spring Data JPA (Hibernate)

Build Tool: Maven

API Testing: Postman

🧩 Project Architecture

 ├── controller  → REST APIs
 
 ├── service   → Business logic
 
 ├── repository  → Database access
 
 ├── entity       → JPA entities
 
 ├── security  → JWT & Security config
 
 └── exception    → Global exception handling

 🔐 Authentication Flow (JWT)

User registers with email & password

Password is encrypted using BCrypt

User logs in using credentials

Server generates JWT token

Client sends token in Authorization header

Secured APIs validate token before allowing access

📌 API Endpoints

POST

GET

PUT

DELETE

🧪 Testing with Postman

Login Request

POST /api/auth/login

{
  "email": "user@gmail.com",
  
  "password": "12345"
}

Authorization Header

Authorization: Bearer <JWT_TOKEN>

▶️ How to Run the Project

# Clone repository
git clone https://github.com/your-username/job-portal-backend.git

# Navigate to project
cd job-portal-backend

# Run application
mvn spring-boot:run

Application runs on:

http://localhost:9090

🧠 Key Learning Outcomes

Implemented secure backend APIs using Spring Boot

Learned JWT-based authentication & authorization

Applied BCrypt for password security

Understood real-world backend architecture

Debugged and handled common HTTP errors (400, 401, 404, 500)

👨‍💻 Author

Ganesh

Backend Developer | Java | Spring Boot

⭐ Future Enhancements

Role-based Authorization (ADMIN / USER)

Swagger API Documentation

Frontend Integration (React)

Cloud Deployment (AWS / Render)
