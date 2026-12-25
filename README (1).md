# Vaccine Management System

## Project Description

The **Vaccine Management System** is a Java-based application built with Spring Boot, Spring Data JPA, and MySQL. It manages vaccine information such as vaccine ID, vaccine name, manufacturer/company, and price.

The application provides service-layer operations to register a vaccine, register multiple vaccines in a batch, count vaccine records, check whether a vaccine ID exists, retrieve all records or selected records, find a vaccine by ID, and delete records by ID, object, or a list of IDs.

> **Current project scope:** The uploaded source contains a model, repository, service interface, service implementation, and a Spring Boot application class. It does not currently contain a REST controller or API endpoints. The sample operations are demonstrated from the application class.

## Technologies Used

- Java 17
- Spring Boot 4.1.1
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

## Project Structure

```text
VaccineManagement/
├── src/
│   ├── main/
│   │   ├── java/com/cat/
│   │   │   ├── VaccineManagementApplication.java
│   │   │   ├── model/
│   │   │   │   └── VaccineDetails.java
│   │   │   ├── repo/
│   │   │   │   └── VaccineRepo.java
│   │   │   └── service/
│   │   │       ├── IVaccineMngmt.java
│   │   │       └── VaccineMngmtService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Main Features

- Register a single vaccine record.
- Register multiple vaccine records in one operation.
- Get the total number of vaccine records.
- Check vaccine availability using its ID.
- Retrieve all vaccine details.
- Retrieve vaccine details for a list of IDs.
- Find a vaccine record by ID.
- Delete a vaccine by ID.
- Delete a vaccine using a vaccine object.
- Delete multiple vaccine records by IDs.

## Vaccine Details

The `VaccineDetails` entity contains these fields:

| Field | Description |
|---|---|
| `id` | Unique vaccine identifier |
| `vaccineName` | Name of the vaccine |
| `vaccineCompany` | Vaccine manufacturer/company |
| `price` | Vaccine price |

## Prerequisites

Install the following before running the project:

- JDK 17 or later
- MySQL Server
- Maven (or use the Maven wrapper included in the project)
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code

## Database Configuration

1. Start your MySQL server.
2. Create a database for the application:

```sql
CREATE DATABASE meghanadb;
```

3. Open `src/main/resources/application.properties`.
4. Configure the database URL, username, and password for your local MySQL setup.

Example configuration:

```properties
spring.application.name=VaccineManagement
spring.datasource.url=jdbc:mysql://localhost:3306/meghanadb
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
```

Set `DB_USERNAME` and `DB_PASSWORD` in your environment before running the application. Do not commit real database credentials to GitHub.

## How to Run

### Using the Maven wrapper on Windows

Open a terminal in the project root folder and run:

```bash
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### Using Maven

```bash
mvn clean install
mvn spring-boot:run
```

The application starts using the configuration in `application.properties`. Ensure MySQL is running and the database credentials are correct.

## Important Notes

- The repository extends `CrudRepository`, which provides standard CRUD operations.
- The service layer contains the vaccine-management operations.
- Hibernate is configured with `ddl-auto=update`, so it can update the database schema based on the entity mapping.
- The current application class contains a sample batch-deletion operation for IDs `105` and `104`. Review or change this sample before running the application if you do not want it to delete those records.
- No REST API endpoints or frontend are included in the uploaded source.

## Future Enhancements

- Add REST controller endpoints for vaccine operations.
- Add input validation and exception handling.
- Add a user-friendly frontend.
- Add authentication and role-based access.
- Add automated tests for service operations.

## Author

Add your name here.
