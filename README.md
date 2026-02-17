# Used Car Management - Spring Backend

A multi-module Java backend for managing used car listings, built incrementally across a university course (Enterprise Java Development). The project demonstrates the evolution from in-memory DAO through raw JDBC to Spring Boot with connection pooling.

## Tech Stack

- **Java 21**
- **Spring Boot 3.2** with REST controllers, validation, and profiles
- **PostgreSQL** with HikariCP connection pooling
- **Gradle** multi-module build
- **MapStruct** for DTO mapping
- **Lombok** for boilerplate reduction
- **Jakarta Servlet API** (earlier modules)
- **Handlebars** for server-side templating (web module)

## Modules

| Module | Description |
|---|---|
| `bdim2323-backend` | Core business logic: model, service layer, DAO interfaces with in-memory and JDBC implementations, custom connection pool |
| `bdim2323-desktop` | Simple desktop UI for testing the backend |
| `bdim2323-web` | Servlet-based REST API with CORS filter, session auth, and Handlebars templates |
| `bdim2323-spring` | Spring Boot REST API with DTO validation, global exception handling, and profile-based config |
| `jdbc-servlet` | Standalone servlet + JDBC lab with DaoFactory pattern, logging filter, Handlebars templates |
| `spring-boot` | Spring Boot + **Spring Data JPA** lab with `JpaRepository`, JPQL queries, H2 in-memory DB, entity relationships |

## Architecture Evolution

1. **Abstract Factory + In-Memory DAO** - `DaoFactory` abstract factory pattern with `MemoryDaoFactory` and `ConcurrentHashMap`-based storage
2. **JDBC DAO** - `JdbcDaoFactory` with raw SQL queries, custom `ConnectionPool` (HikariCP-style), config-driven factory selection
3. **Servlet Web Layer** - `CarApiServlet` with JSON REST API, CORS filter, session-based auth, Handlebars templates
4. **Spring Boot** - `@RestController`, `@Valid` DTOs with MapStruct mapping, `@RestControllerAdvice` exception handler, Spring profiles (`memory` / `jdbc`)
5. **Spring Data JPA** - `JpaRepository` interfaces, JPQL queries, entity relationships, H2 in-memory database

## REST API (`/api/cars`)

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/cars` | List all cars (optional `?brand=` filter) |
| `GET` | `/api/cars/{id}` | Get car by ID |
| `POST` | `/api/cars` | Create new car (validated request body) |
| `PUT` | `/api/cars/{id}` | Update car |
| `DELETE` | `/api/cars/{id}` | Delete car |

## Error Handling

Global `@RestControllerAdvice` exception handler with proper HTTP status codes:

- `400` - Validation errors (field-level messages) and illegal arguments
- `404` - Car not found
- `500` - Database errors and unexpected exceptions

## Getting Started

```bash
# Run the Spring Boot module
./gradlew :bdim2323-spring:bootRun
```

Requires a PostgreSQL database. Configure credentials via environment variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`) or in `application-jdbc.properties`.
