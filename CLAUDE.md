# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Development Commands

### Docker Setup (Recommended)
- `docker-compose up -d` - Start PostgreSQL database and optional pgAdmin in background
- `docker-compose down` - Stop and remove containers
- `docker-compose logs -f postgres` - View PostgreSQL logs
- `docker-compose ps` - Check container status

### Build and Run
- `mvn clean install` - Build the project and install dependencies
- `mvn spring-boot:run` - Run the Spring Boot application (starts on http://localhost:8080)
- `mvn test` - Run tests
- `mvn flyway:migrate` - Run Flyway migrations manually
- `mvn flyway:info` - Show migration status

### Database Setup
**Option 1: Using Docker Compose (Recommended)**
1. Run `docker-compose up -d` to start PostgreSQL
2. Database will be automatically created with Flyway migrations

**Option 2: Manual PostgreSQL Setup**
1. Create PostgreSQL database: `CREATE DATABASE mydb;`
2. Update database credentials in `src/main/resources/application.yml`
3. Flyway will automatically create tables on application startup

## Architecture Overview

This is a Spring Boot 3 application using MyBatis Plus for ORM and PostgreSQL as the database. The project follows a standard layered architecture:

**Layer Structure:**
- **Controller Layer** (`controller/`) - REST API endpoints
- **Service Layer** (`service/`) - Business logic interfaces and implementations
- **Data Access Layer** (`mapper/`) - MyBatis mapper interfaces for database operations
- **Entity Layer** (`entity/`) - JPA/MyBatis entities
- **DTO Layer** (`dto/`) - Data Transfer Objects for API requests/responses

### Key Architectural Patterns

**MyBatis Plus Integration:**
- Uses MyBatis Plus for enhanced ORM capabilities over standard MyBatis
- Mapper interfaces in `mapper/` correspond to XML mapping files in `src/main/resources/mapper/`
- Automatic pagination, soft delete, and camel case conversion configured

**Data Flow:**
1. REST requests hit `UserController` endpoints
2. Controller validates input using Jakarta validation (DTOs)
3. Service layer handles business logic and transaction management
4. MyBatis mappers execute database operations
5. Responses flow back through the layers as DTOs

**Configuration Highlights:**
- MyBatis Plus configured in `MybatisPlusConfig.java` with pagination plugin
- Flyway for database migrations with automatic schema versioning
- Soft delete enabled with `deleted` field (1=deleted, 0=active)
- Automatic timestamp handling for `create_time` and `update_time`
- CORS enabled for cross-origin requests
- SQL logging enabled for development
- Docker Compose for easy PostgreSQL setup

**Database Schema:**
- Primary table: `users` with soft delete support
- Uses BIGSERIAL for auto-incrementing IDs
- Timestamp fields for audit trails
- Unique constraints on username and email
- Schema managed by Flyway migrations in `src/main/resources/db/migration/`

**Flyway Database Migrations:**
- Migrations located in `src/main/resources/db/migration/`
- Naming convention: `V{version}__Description.sql`
- Automatically runs on application startup
- Tracks applied migrations in `flyway_schema_history` table
- Use `mvn flyway:migrate` for manual migration execution

## Technology Stack Details

- **Spring Boot 3.2.0** with Java 17
- **MyBatis Plus 3.5.4** for ORM with enhanced features
- **PostgreSQL** as the primary database
- **Flyway** for database schema migrations
- **Spring Validation** for request validation
- **Lombok** for reducing boilerplate code
- **Maven** for build management
- **Docker Compose** for containerized database setup

## Key Files to Understand

- `src/main/resources/application.yml` - Database connection, Flyway, and MyBatis configuration
- `src/main/java/com/example/springbootmybatisdemo/config/MybatisPlusConfig.java` - MyBatis Plus setup
- `src/main/resources/mapper/UserMapper.xml` - SQL mappings for custom queries
- `src/main/resources/db/migration/V1__Create_users_table.sql` - Database schema migration
- `docker-compose.yml` - PostgreSQL and pgAdmin container configuration