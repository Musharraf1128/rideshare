# RideShare Backend

This is a Spring Boot application for a Ride Sharing service, implemented as part of the student assignment.

## Features

- **User Registration & Login**: JWT-based authentication with `ROLE_USER` and `ROLE_DRIVER`.
- **Ride Management**:
    - Users can request rides.
    - Drivers can view pending ride requests.
    - Drivers can accept rides.
    - Users or Drivers can complete rides.
    - Users can view their ride history.
- **Input Validation**: Uses Jakarta Validation constraints.
- **Global Exception Handling**: Centralized error handling for cleaner API responses.

## Tech Stack

- Java 17
- Spring Boot 3+
- MongoDB
- Spring Security + JWT

## API Endpoints

| Role | Endpoint | Method | Description |
|---|---|---|---|
| PUBLIC | `/api/auth/register` | POST | Register a new user or driver |
| PUBLIC | `/api/auth/login` | POST | Login and receive JWT token |
| USER | `/api/v1/rides` | POST | Request a new ride |
| USER | `/api/v1/user/rides` | GET | View my rides |
| DRIVER | `/api/v1/driver/rides/requests` | GET | View all pending ride requests |
| DRIVER | `/api/v1/driver/rides/{id}/accept` | POST | Accept a ride request |
| USER/DRIVER | `/api/v1/rides/{id}/complete` | POST | Mark a ride as completed |

## Running the Application

1.  **Prerequisites**:
    - Java 17+ installed
    - Maven installed
    - MongoDB running locally on port 27017

2.  **Build**:
    ```bash
    mvn clean install
    ```

3.  **Run**:
    ```bash
    mvn spring-boot:run
    ```

## Testing with CURL

**Register User:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
-H "Content-Type: application/json" \
-d '{"username":"john","password":"1234","role":"ROLE_USER"}'
```

**Register Driver:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
-H "Content-Type: application/json" \
-d '{"username":"driver1","password":"abcd","role":"ROLE_DRIVER"}'
```

**Login:**
```bash
curl -X POST http://localhost:8081/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"john","password":"1234"}'
```

**Create Ride:**
```bash
curl -X POST http://localhost:8081/api/v1/rides \
-H "Authorization: Bearer <token>" \
-d '{"pickupLocation":"Koramangala","dropLocation":"Indiranagar"}'
```
