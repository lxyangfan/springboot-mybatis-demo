# Spring Boot 3 + MyBatis Plus + PostgreSQL Demo

This is a Spring Boot 3 project demonstrating integration with PostgreSQL, MyBatis Plus, and REST API functionality.

## Technology Stack

- **Spring Boot 3.2.0**
- **PostgreSQL** - Database
- **MyBatis Plus 3.5.4** - ORM framework
- **Spring Web** - REST API
- **Spring Validation** - Request validation
- **Lombok** - Reduce boilerplate code
- **Maven** - Build tool

## Project Structure

```
src/main/java/com/example/springbootmybatisdemo/
├── SpringbootMybatisDemoApplication.java  # Main application class
├── config/
│   └── MybatisPlusConfig.java             # MyBatis Plus configuration
├── controller/
│   └── UserController.java                # REST API endpoints
├── dto/
│   └── UserDTO.java                       # Data Transfer Object
├── entity/
│   └── User.java                          # Entity class
├── mapper/
│   └── UserMapper.java                    # MyBatis mapper interface
└── service/
    ├── UserService.java                   # Service interface
    └── impl/
        └── UserServiceImpl.java           # Service implementation
```

## Database Setup

1. Install PostgreSQL on your system
2. Create a database:
   ```sql
   CREATE DATABASE mydb;
   ```
3. Create the users table:
   ```sql
   CREATE TABLE users (
       id BIGSERIAL PRIMARY KEY,
       username VARCHAR(50) NOT NULL UNIQUE,
       email VARCHAR(100) NOT NULL UNIQUE,
       password VARCHAR(255) NOT NULL,
       create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
       update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
       deleted INTEGER DEFAULT 0
   );
   ```

## Configuration

Update `application.yml` with your PostgreSQL connection details:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/mydb
    username: your_postgresql_username
    password: your_postgresql_password
```

## Running the Application

1. Install dependencies:
   ```bash
   mvn clean install
   ```

2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Users

- `GET /api/users` - Get all users (with pagination)
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/username/{username}` - Get user by username
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user (soft delete)

### Example Requests

**Create User:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123"
  }'
```

**Get Users (with pagination):**
```bash
curl "http://localhost:8080/api/users?current=1&size=10"
```

## Features

- **Pagination**: MyBatis Plus pagination support
- **Soft Delete**: Logical delete with MyBatis Plus
- **Auto-fill**: Automatic timestamp filling
- **Validation**: Jakarta validation for DTOs
- **CORS**: Cross-origin resource sharing enabled
- **Logging**: SQL logging enabled

## Dependencies

Key Maven dependencies include:

- `spring-boot-starter-web`
- `mybatis-plus-boot-starter`
- `postgresql`
- `spring-boot-starter-validation`
- `lombok`
- `spring-boot-starter-test`