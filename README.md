# Hospital Management System - Backend API

Spring Boot REST API with MongoDB Atlas for a hospital management system.

## Quick Start

### For You (Sharing the Project):

1. **Whitelist your friend's IP in MongoDB Atlas:**
   - Go to https://cloud.mongodb.com → Network Access
   - Click "Add IP Address" → "Allow Access from Anywhere" (0.0.0.0/0) for easy setup
   - Or add their specific IP address

2. **Create a shareable package:**
   ```bash
   ./create-shareable-package.sh
   ```
   This creates `hospital-backend.zip` with everything needed (credentials included).

3. **Send the zip file** to your friend via email, cloud storage, or Git.

### For Your Friend (Receiving the Project):

1. Extract the zip file or clone the repository
2. If you cloned from GitHub (not the zip), copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties` and add your MongoDB Atlas connection string.
3. Run:
   ```bash
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```
4. API will be available at `http://localhost:8080/api`

See `QUICK_START.md` for detailed instructions.

## API Endpoints

Base URL: `http://localhost:8080/api`

- **Patients**: `/api/patients` (GET, POST, PUT, DELETE)
- **Appointments**: `/api/appointments` (GET, POST, PUT, DELETE)
- **Staff**: `/api/staff` (GET, POST, PUT, DELETE)
- **Pharmacy**: `/api/pharmacy/inventory` (GET, POST, PUT, DELETE)
- **Billing**: `/api/billing` (GET, GET /unpaid, PUT /{id}/pay)
- **Facility**: `/api/facility/beds` (GET, GET /available, PUT /{roomId}/{bedNum}/{status})

All endpoints return JSON and accept JSON request bodies.

## MongoDB Configuration

1. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties`.
2. Replace the placeholders in `application.properties` with your MongoDB Atlas URI and database name.

**Important:** Whitelist your IP (or `0.0.0.0/0` for testing only) in MongoDB Atlas → Network Access. Never commit `application.properties` with real credentials (it is listed in `.gitignore`).

## Technology Stack

- Java 17
- Spring Boot 4.0.1
- MongoDB Atlas
- Maven

## Documentation

- `QUICK_START.md` - Quick setup guide for your friend
- `SHARING_GUIDE.md` - Detailed guide on sharing and MongoDB setup
- `SETUP_INSTRUCTIONS.md` - Alternative setup instructions
