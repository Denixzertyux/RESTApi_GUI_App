# Project Setup Instructions

## Prerequisites
- Java 17 or higher
- Maven (or use the included Maven wrapper: `./mvnw`)
- MongoDB Atlas account access

## Setup Steps

### 1. Clone/Download the Project
If you received this as a zip file, extract it. If it's from Git, clone the repository.

### 2. Configure MongoDB Connection

#### Option A: Using application.properties (Recommended)
1. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties`
2. Replace the placeholders in the connection string with your MongoDB Atlas credentials:
   - `<username>` - Your MongoDB Atlas username
   - `<password>` - Your MongoDB Atlas password
   - `<cluster-url>` - Your cluster URL (e.g., `hospitaldb.ipjwjfs.mongodb.net`)

#### Option B: Using Environment Variables
Set the following environment variable:
```bash
export SPRING_DATA_MONGODB_URI="mongodb+srv://username:password@cluster-url/hospital_db?retryWrites=true&w=majority&appName=demo"
```

### 3. Build and Run the Project

Using Maven wrapper (recommended):
```bash
./mvnw clean install
./mvnw spring-boot:run
```

Or using Maven (if installed):
```bash
mvn clean install
mvn spring-boot:run
```

### 4. Verify the Application
The application should start on `http://localhost:8080`

Test the API:
```bash
curl http://localhost:8080/api/patients
```

## API Endpoints

Base URL: `http://localhost:8080/api`

- **Patients**: `/api/patients`
- **Appointments**: `/api/appointments`
- **Staff**: `/api/staff`
- **Pharmacy**: `/api/pharmacy`
- **Billing**: `/api/billing`
- **Facility**: `/api/facility`

See the main README or API documentation for detailed endpoint information.
