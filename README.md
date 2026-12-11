# Suraksha | Personal Safety & Emergency Response Platform

**Suraksha** is a web-based personal safety platform built with Spring Boot and PostgreSQL. It aims to make everyday journeys safer through journey monitoring, emergency incident reporting, trusted contacts, and location-based safety information.

The platform brings together personal safety tools in one place, helping users stay connected and enabling timely alerts when something goes wrong.

---

## Features

- **Journey Management** – Create and monitor journeys.
- **Trusted Contacts** – Maintain a list of trusted people for emergency communication.
- **Overdue Journey Alerts** – Detect overdue journeys and trigger alerts.
- **Incident Reporting** – Submit reports about safety-related incidents.
- **Dangerous Location Information** – View information about potentially unsafe locations.
- **Emergency Services** – Access nearby police station information.
- **SMS Notifications** – Integrates with TextBee for sending notifications.

---

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Frontend | Thymeleaf, HTML, CSS, JavaScript |
| Security | Spring Security |
| Build Tool | Maven |
| SMS Integration | TextBee API |
| Location Services | Geoapify API |

---

## Application Architecture

The application follows a layered architecture to separate responsibilities and keep the codebase maintainable.

```text
Suraksha
│
├── config
│   └── SecurityConfig
│
├── controller
│   ├── JourneyController
│   ├── IncidentReportController
│   ├── DangerousLocationController
│   ├── OverdueAlertController
│   ├── PoliceStationController
│   ├── TrustedController
│   └── UserController
│
├── model
│   ├── Users
│   ├── journeys
│   ├── IncidentReport
│   └── trustedContacts
│
├── repository
│
├── service
│   ├── JourneyService
│   ├── OverdueScheduler
│   ├── TextBeeService
│   └── UserService
│
└── resources
    ├── static
    │   ├── css
    │   ├── js
    │   └── img
    │
    └── templates
```

---

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java (compatible with the version specified in `pom.xml`)
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/SnehaTallewar/Suraksha.git
cd Suraksha
```

### 2. Configure the database

Create a PostgreSQL database named:

```sql
CREATE DATABASE "Suraksha";
```

Configure the database connection in `src/main/resources/application.properties`.

The application uses environment variables for sensitive credentials.

### 3. Configure environment variables

Set the following environment variables before running the application:

| Variable | Purpose |
|---|---|
| `POSTGRES_PASSWORD` | PostgreSQL database password |
| `TEXTBEE_API_KEY` | TextBee API key |
| `GEO_API_KEY` | Geoapify API key |

Do not commit actual API keys, passwords, or other credentials to GitHub.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

Once the application starts, access it at:

```text
http://localhost:8080
```

---

## Configuration Notes

The application uses the following integrations:

- **TextBee:** SMS notification functionality.
- **Geoapify:** Location-related services.
- **PostgreSQL:** Persistent application data storage.

The database schema must be compatible with the application's JPA entities because Hibernate is configured to validate the schema rather than create it automatically.

---

## Project Structure

```text
Suraksha/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── .gitignore
```

---

## Future Improvements

Potential areas for further development include:

- Real-time location sharing.
- Enhanced emergency notification workflows.
- Improved safety insights through location data.
- Expanded incident analytics.

---

## Author

**Sneha Tallewar**

[GitHub](https://github.com/SnehaTallewar)

---

*Suraksha is a technology-driven initiative focused on making personal safety and emergency response more accessible.*
