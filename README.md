# DataNex Week 01 Task - Build First Spring Boot REST API

A modern RESTful API service built with Java and Spring Boot as part of the DataNex Backend Development Internship (Week 01). This project demonstrates the core fundamentals of Spring Boot, layered architecture (Controller-Service-Model), HTTP request handling, response formatting, status codes, and CRUD operations.

---

## 🚀 Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 4.1.0 (Spring Web MVC)
- **Build Tool:** Maven (Wrapper included)
- **Architecture:** Layered REST Architecture (Controller ➔ Service ➔ In-Memory Model)

---

## 📁 Project Structure

```text
rafaywaseem/
├── src/
│   ├── main/
│   │   ├── java/com/app/rafaywaseem/
│   │   │   ├── controller/
│   │   │   │   ├── HealthController.java   # API health check endpoint
│   │   │   │   └── UserController.java     # User CRUD endpoints
│   │   │   ├── model/
│   │   │   │   └── User.java               # User data model
│   │   │   ├── service/
│   │   │   │   └── UserService.java        # Business logic & in-memory data store
│   │   │   └── RafaywaseemApplication.java # Spring Boot application entry point
│   │   └── resources/
│   │       └── application.properties      # Application configuration
│   └── test/                               # Unit & Integration tests
├── pom.xml                                 # Maven dependencies & build configuration
└── README.md                               # Project documentation
```

---

## 📡 API Endpoints

Base URL: `http://localhost:8080`

### 1. Health Check
Checks if the API service is up and running.

- **URL:** `/api/v1/health`
- **Method:** `GET`
- **Response:** `200 OK`
```json
{
  "version": "1.0.0",
  "message": "API is running",
  "status": "UP"
}
```

---

### 2. User Management (CRUD)

| Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/users` | Get all users | `200 OK` |
| `GET` | `/api/v1/users/{id}` | Get user by ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/v1/users` | Create a new user | `201 Created` |
| `PUT` | `/api/v1/users/{id}` | Update an existing user | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/v1/users/{id}` | Delete user by ID | `204 No Content` / `404 Not Found` |

---

### 📝 Request & Response Examples

#### 🔹 Get All Users
- **GET** `http://localhost:8080/api/v1/users`
- **Response (`200 OK`):**
```json
[
  {
    "id": 1,
    "name": "Rafay Waseem",
    "email": "rafaywaseem123@gmail.com",
    "age": 20
  },
  {
    "id": 2,
    "name": "Wasay Waseem",
    "email": "wasaywaseem123@gmail.com",
    "age": 17
  },
  {
    "id": 3,
    "name": "Ahmed Naeem",
    "email": "ahmednaeem123@gmail.com",
    "age": 15
  }
]
```

#### 🔹 Get User by ID
- **GET** `http://localhost:8080/api/v1/users/1`
- **Response (`200 OK`):**
```json
{
  "id": 1,
  "name": "Rafay Waseem",
  "email": "rafaywaseem123@gmail.com",
  "age": 20
}
```

#### 🔹 Create User
- **POST** `http://localhost:8080/api/v1/users`
- **Request Body:**
```json
{
  "name": "John Doe",
  "email": "johndoe@example.com",
  "age": 25
}
```
- **Response (`201 Created`):**
```json
{
  "id": 4,
  "name": "John Doe",
  "email": "johndoe@example.com",
  "age": 25
}
```

#### 🔹 Update User
- **PUT** `http://localhost:8080/api/v1/users/1`
- **Request Body:**
```json
{
  "name": "Rafay Waseem (Updated)",
  "email": "rafay.updated@gmail.com",
  "age": 21
}
```
- **Response (`200 OK`):**
```json
{
  "id": 1,
  "name": "Rafay Waseem (Updated)",
  "email": "rafay.updated@gmail.com",
  "age": 21
}
```

#### 🔹 Delete User
- **DELETE** `http://localhost:8080/api/v1/users/1`
- **Response:** `204 No Content`

---

## 🛠️ How to Run Locally

### Prerequisites
- **Java 17** or higher
- **Maven** (or use the included `./mvnw` wrapper)
- **Git**

### Installation & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com/RafayWaseem/DATANEX-WEEK01-TASK-build-first-Spring-Boot-REST-API.git
   cd DATANEX-WEEK01-TASK-build-first-Spring-Boot-REST-API
   ```

2. **Build and Run:**
   - On Windows:
     ```cmd
     mvnw.cmd spring-boot:run
     ```
   - On Linux/macOS:
     ```bash
     ./mvnw spring-boot:run
     ```

3. **Verify:**
   Open your browser or API client (Postman, cURL) and navigate to:
   ```
   http://localhost:8080/api/v1/health
   ```

---

## 👨‍💻 Author
- **Rafay Waseem**
- GitHub: [@RafayWaseem](https://github.com/RafayWaseem)
