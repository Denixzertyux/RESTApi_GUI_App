# Quick Start Guide for Your Friend

## Prerequisites
- Java 17 or higher
- Maven (or use the included Maven wrapper: `./mvnw`)

## Setup Steps

### 1. Extract/Clone the Project
- If you received a zip file, extract it
- If it's from Git, clone the repository

### 2. Build and Run
```bash
cd demo
./mvnw clean install
./mvnw spring-boot:run
```

That's it! The MongoDB connection is already configured in `application.properties`.

### 3. Test the API
The application runs on `http://localhost:8080`

Test it:
```bash
curl http://localhost:8080/api/patients
```

## API Endpoints

Base URL: `http://localhost:8080/api`

- **Patients**: `GET/POST/PUT/DELETE /api/patients`
- **Appointments**: `GET/POST/PUT/DELETE /api/appointments`
- **Staff**: `GET/POST/PUT/DELETE /api/staff`
- **Pharmacy**: `GET/POST/PUT/DELETE /api/pharmacy`
- **Billing**: `GET /api/billing`, `GET /api/billing/unpaid`, `PUT /api/billing/{id}/pay`
- **Facility**: `GET /api/facility/beds`, `GET /api/facility/beds/available`, `PUT /api/facility/beds/{roomId}/{bedNum}/{status}`

All endpoints accept JSON and return JSON responses.
