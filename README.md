# Portfolio API

A backend REST API built with Spring Boot. Handles user authentication with JWT and stores data in PostgreSQL.

## Stack

- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL 16
- Hibernate / JPA
- HikariCP
- Swagger (OpenAPI 3)
- Gradle

## Setup

### 1. PostgreSQL

```sql
CREATE USER movie_user WITH PASSWORD '1234';
CREATE DATABASE portfolio_db OWNER movie_user;
GRANT ALL PRIVILEGES ON DATABASE portfolio_db TO movie_user;
```

### 2. Run

```bash
./gradlew bootRun
```

App runs on `http://localhost:8080`

## Swagger

```
http://localhost:8080/swagger-ui/index.html
```

## Auth

Send a POST request to `/api/auth/login` to get a JWT token, then include it in requests:

```
Authorization: Bearer <token>
```

## Project Structure

```
config/       → Security, Swagger
controller/   → AuthController, PortfolioController
dto/          → Request/response models
entity/       → DB entities
exception/    → Error handling
repository/   → JPA repositories
security/     → JWT filter
service/      → Business logic
```


## Notes

- Passwords stored with BCrypt
- Token expiry: 1 hour
- Swagger is open (no auth needed)
