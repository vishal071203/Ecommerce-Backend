# E-commerce Full Backend (Java 8, Spring Boot 2.3.12)

This project is a more complete Spring Boot e-commerce backend targeting **Java 8**.
It includes:

- User registration and login (JWT)
- Role-based access control (ROLE_USER, ROLE_ADMIN)
- Product & Category CRUD APIs
- Shopping Cart APIs (add, view, clear)
- Order creation from cart
- H2 in-memory DB for easy local run
- Optional Docker Compose for PostgreSQL
- Swagger UI for API documentation

## Quick start (H2, Java 8)


Requirements:
- Java 8 (JDK 1.8)
- Maven 3.x

Steps:

1. Unzip the project
2. From project root run:
```
mvn clean package
mvn spring-boot:run
```
or
```
mvn clean package
java -jar target/ecommerce-full-1.0.0.jar
```

3. Open Swagger UI:
http://localhost:8080/swagger-ui.html

4. H2 Console:
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:ecomdb
User: sa  Password: (empty)

## Default users (created on startup)
- admin / adminpass  (ROLE_ADMIN, ROLE_USER)
- user  / userpass   (ROLE_USER)

## Example: Obtain JWT
POST http://localhost:8080/api/auth/login
Body:
```
{ "username": "admin", "password": "adminpass" }
```
Response: `{ "token": "<JWT_TOKEN>", "username": "admin" }`

Use returned token in Authorization header for protected endpoints:
`Authorization: Bearer <JWT_TOKEN>`

## Notes
- This is a development demo. Replace `jwt.secret` in application.properties for production.
- To use PostgreSQL, start the database via `docker-compose up -d` and change application.properties accordingly.
- Tests are not fully implemented but `spring-boot-starter-test` is included.

