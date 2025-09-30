# Ministry of Justice Task Manager

A Spring Boot RESTful API for managing tasks, built for the Ministry of Justice. Supports CRUD operations, validation, and error handling.

## Features
- Create, Read, Update, and Delete tasks
- Input validation using Hibernate Validator
- Global exception handling
- In-memory H2 database for easy setup
- Swagger documentation for API endpoints
- Unit and integration tests
- Maven build tool

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate Validator
- H2 Database
- Swagger (Springfox)
- JUnit and Mockito for testing
- Maven
- Lombok

## Getting Started
### 1. Clone the repository:
```bash
git clone
```

### 2. Build the project using Maven:
```bash
cd ministry-of-justice
mvn clean install
```

### 3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8088`.

### 4. Access Swagger UI:
Open your browser and navigate to `http://localhost:8088/ministry-of-justice/api/v1/swagger-ui/index.html` to explore the API endpoints.

## API Endpoints
- `POST /api/tasks`: Create a new task
- `GET /api/tasks`: Retrieve all tasks
- `GET /api/tasks/{id}`: Retrieve a task by ID
- `PUT /api/tasks/{id}`: Update a task by ID
- `DELETE /api/tasks/{id}`: Delete a task by ID

## Example Task JSON
```json
{
  "title": "Sample Task",
  "description": "Details about the task",
  "status": "PENDING",
  "dueDate": "2024-06-15T14:30:00"
}
```

## Validation
- All request bodies are validated.
- If validation fails, a `400 Bad Request` response is returned with a message list all errors.
- Common validation rules include:
  - Title: Must not be empty and must be between 1 and 100 characters.
  - Description: Optional, but if provided, must not exceed 500 characters.
  - Status: Must be one of the predefined values (PENDING, IN_PROGRESS, COMPLETED).
  - Due Date: Must be a future date.

## Error Handling
- Global exception handling is implemented using `@ControllerAdvice`.
- Common error responses include:
  - `400 Bad Request`: For validation errors.
  - `404 Not Found`: When a task with the specified ID does not exist.
  - `500 Internal Server Error`: For unexpected server errors.

## Running Tests
To run unit and integration tests, use the following command:
```bash
mvn test
```

## Development Notes
- Ensure Maven uses the -parameters flag to retain parameter names for validation messages:
```xml
<compilerArgs>
    <arg>-parameters</arg>
</compilerArgs>
```
- The H2 database is used for development and testing. For production, consider switching to a more robust database like PostgreSQL or MySQL.
- All validation errors are aggregated and returned as a single message.
- Security measures such as authentication and authorization are not implemented in this version.
- Proper logging should be added for better monitoring and debugging.
- Consider adding pagination for the `GET /api/tasks` endpoint to handle large datasets.
- Ensure to handle edge cases and improve error handling as needed.