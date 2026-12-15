# Online School System (OSS)

OSS is a Spring Boot REST application for managing online school courses and student registrations. It provides APIs for creating courses, enrolling students in courses, and retrieving student records.

## Features

- Create courses with a name, description, and credit count
- Register students for existing courses
- Retrieve a student by ID
- Validate request data
- Prevent duplicate student email addresses
- Return consistent HTTP error responses

## Technology Stack

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- Hibernate
- H2 in-memory database
- Maven

## Prerequisites

- JDK 17 or newer
- Maven 3.6 or newer

Check the installed versions:

```bash
java -version
mvn -version
```

## Getting Started

Clone the repository and enter the project directory:

```bash
git clone https://github.com/ShubhamKapse123/OSS.git
cd OSS
```

Start the application:

```bash
mvn spring-boot:run
```

The application is available at `http://localhost:8080`.

## Configuration

The default server configuration is located in `src/main/resources/application.properties`:

```properties
server.port=8080
```

The H2 database is configured by Spring Boot's runtime defaults. Data is stored in memory and is reset when the application restarts.

## API Endpoints

### Create a course

```http
POST /courses
Content-Type: application/json
```

Request body:

```json
{
  "courseName": "Java Fundamentals",
  "courseDescription": "Core Java concepts and programming practices",
  "credits": 4
}
```

Validation:

- `courseName` is required
- `courseDescription` is required
- `credits` must be between 1 and 10

Success response: `201 Created`

```json
{
  "courseId": 1,
  "courseName": "Java Fundamentals",
  "courseDescription": "Core Java concepts and programming practices",
  "credits": 4,
  "massage": "Course created successfully"
}
```

### Register a student

```http
POST /students/{courseId}
Content-Type: application/json
```

Request body:

```json
{
  "firstName": "Asha",
  "lastName": "Rao",
  "email": "asha@school.test"
}
```

Validation:

- `firstName` is required
- `lastName` is required
- `email` is required and must be a valid email address
- The course ID must identify an existing course
- Email addresses must be unique, ignoring case

Success response: `201 Created`

### Get a student

```http
GET /students/{studentId}
```

Success response: `200 OK`

## Error Responses

API validation and resource errors use JSON responses:

| Status | Meaning |
| --- | --- |
| `400 Bad Request` | Request validation failed |
| `404 Not Found` | Course or student could not be found |
| `409 Conflict` | A student email already exists |

Example:

```json
{
  "status": 404,
  "message": "student missing"
}
```

## Testing

Run the test suite with Maven:

```bash
mvn test
```

The tests cover controller contracts, service behavior, and JPA mappings.

## Building

Create the WAR package:

```bash
mvn clean package
```

The generated artifact is written to `target/OSS-1.0-SNAPSHOT.war`.

## Project Structure

```text
src/
  main/
    java/com/company/onlineschool/
      controller/       REST controllers
      dto/              API request and response models
      entity/           JPA entities
      exception/        API exceptions and error handling
      repository/       Spring Data repositories
      service/          Business service interfaces and implementations
    resources/
      application.properties
    webapp/
  test/java/           Application tests
pom.xml                Maven configuration
```
