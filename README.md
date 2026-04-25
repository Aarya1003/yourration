# Your Ration - Backend

A simple Spring Boot backend for a Smart Public Distribution System.

## Tech Stack

- Java 21
- Spring Boot 3.4.5 (Web, Data JPA, Security, DevTools)
- MySQL 8
- Lombok
- JJWT 0.12.6 (JSON Web Tokens)

## Prerequisites

1. Java 21 installed (`java -version`)
2. Maven 3.9+ installed (`mvn -version`)
3. MySQL running on `localhost:3306` with user `root` / password `root`
4. A database named `yourration` created:
   ```sql
   CREATE DATABASE yourration;
   ```

## Running the Application

```bash
mvn clean spring-boot:run
```

The app starts on **http://localhost:8081**.

All tables are auto-created by Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

## First Run

The **very first user** you register through `POST /api/auth/register`
automatically gets the `ADMIN` role. Every user registered after that gets the
`USER` role.

## Authentication

- `POST /api/auth/register` and `POST /api/auth/login` are public.
- All other endpoints require a JWT token.
- Send the token on protected requests using the header:
  ```
  Authorization: Bearer <token>
  ```
- Token validity: 24 hours.

## Package Structure

```
com.yourration.backend
├── config/         JWT util, JWT filter, Security config
├── controller/     REST controllers
├── service/        Business logic
├── repository/     Spring Data JPA interfaces
├── entity/         JPA entities
├── dto/
│   ├── request/    Incoming payloads
│   └── response/   Outgoing payloads (incl. ApiResponse)
├── enums/          Role, SlotStatus, DeliveryStatus
└── exception/      GlobalExceptionHandler
```

## Standard Response Format

Every controller returns an `ApiResponse`:

```json
{ "success": true,  "message": "Done successfully", "data": { } }
{ "success": false, "message": "Something went wrong", "data": null }
```

## Quick Sanity Check (curl)

```bash
# 1. Register the first user (becomes ADMIN)
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName":"Admin User",
    "phoneNumber":"9000000000",
    "password":"admin123",
    "aadhaarNumber":"111122223333",
    "isElderly":false,
    "familyMembers":[]
  }'

# 2. Log in
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"phoneNumber":"9000000000","password":"admin123"}'

# 3. Use the returned token
curl http://localhost:8081/api/auth/me \
  -H "Authorization: Bearer <PASTE_TOKEN_HERE>"
```

## Note on Passwords

Passwords are hashed with BCrypt before being stored. Spring Security
requires a `PasswordEncoder` bean, so plaintext storage is not practical.
