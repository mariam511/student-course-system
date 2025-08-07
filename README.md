# Student-Course Management System

A simple Spring Boot backend system for managing students, courses, and course categories.


## 🚀 Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- H2 In-Memory Database
- Maven

## 🌐 Server Info

- **Port**: `8081`
- Accessible at: `http://localhost:8081`

## 🏗️ Project Structure

```
src
└── main
    ├── java
    │   └── com.example.demo
    │       ├── controller
    │       ├── dto
    │       ├── entity
    │       ├── repository
    │       └── service
    └── resources
        ├── application.properties
```

## 🧪 Example Student

The project includes a student created with the following data:

```json
{
  "name": "Mariam Ayman",
  "email": "mariam@example.com",
  "age": 22
}
```

You can fetch it via:  
`GET http://localhost:8081/students`

Or create a new one via:  
`POST http://localhost:8081/students`

## ⚙️ How to Run

1. Clone the project.
2. Open it in IntelliJ or any IDE with Maven.
3. Run the application.
4. The app will start on [http://localhost:8081](http://localhost:8081)

## 🧩 H2 Database Console

- Visit: [http://localhost:8081/h2-console](http://localhost:8081/h2-console)
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: *(leave blank)*

## 📁 API Endpoints

| Method | Endpoint             | Description             |
|--------|----------------------|-------------------------|
| GET    | /students            | List all students       |
| POST   | /students            | Create new student      |
| GET    | /courses             | List all courses        |
| POST   | /courses             | Create new course       |
| GET    | /categories          | List all categories     |
| POST   | /categories          | Create new category     |

## 📝 Author

Mariam Ayman  
Demo project for backend learning using Spring Boot.