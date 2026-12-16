# Task Management API

A RESTful task management API built with **Java 25**, **Spring Boot 4.2.0**, and **PostgreSQL**. It provides task CRUD operations, dynamic filtering, keyword search, sorting, and pagination, with request validation, centralized exception handling, and database schema management through Flyway migrations.

## Features

- **Task Management:** Create, retrieve, update, and delete tasks.
- **Task Properties:** UUID identifiers, priority levels (`LOW`, `MEDIUM`, `HIGH`, `URGENT`), and statuses (`PENDING`, `IN_PROGRESS`, `COMPLETED`).
- **Dynamic Filtering:** Filter tasks by priority, status, and due date range.
- **Keyword Search:** Case-insensitive search across task titles and descriptions.
- **Sorting:** Sort by title, due date, or creation timestamp in ascending or descending order.
- **Pagination:** Configurable page number and page size.
- **Request Validation:** Jakarta Bean Validation with field-specific error messages.
- **Centralized Exception Handling:** Consistent API error responses through a global exception handler.
- **Database Constraint Translation:** Converts PostgreSQL constraint violations into application-level errors.
- **Database Migrations:** Version-controlled schema management using Flyway.
- **API Testing:** Postman collection for manual endpoint testing.

## Tech Stack

| Technology              | Purpose                         |
| ----------------------- | ------------------------------- |
| Java 25                 | Programming language            |
| Spring Boot 4.2.0       | Application framework           |
| Spring Web MVC          | REST API development            |
| Spring Data JPA         | Data access and persistence     |
| Hibernate               | ORM implementation              |
| PostgreSQL              | Relational database             |
| Flyway                  | Database schema migrations      |
| Jakarta Bean Validation | Request validation              |
| Lombok                  | Boilerplate reduction           |
| Maven                   | Dependency and build management |
| JUnit 5 / Mockito       | Automated testing               |

## Project Structure

```text
src/main/java/com/doj0/task_management_api/
├── TaskManagementApiApplication.java
├── controller/
│   └── TaskController.java
├── service/
│   └── TaskService.java
├── repository/
│   └── TaskRepository.java
├── specification/
│   └── TaskSpecification.java
├── mapper/
│   └── task/
│       └── TaskMapper.java
├── domain/
│   ├── model/
│   │   └── Task.java
│   └── enums/
│       ├── TaskPriority.java
│       ├── TaskStatus.java
│       └── sorting/
│           └── TaskSortField.java
├── dto/
│   ├── ErrorResponse.java
│   └── task/
│       ├── request/
│       │   ├── CreateTaskRequest.java
│       │   ├── UpdateTaskRequest.java
│       │   └── TaskSearchRequest.java
│       └── response/
│           └── TaskResponse.java
└── exception/
    ├── GlobalExceptionHandler.java
    ├── custom/
    │   └── TaskNotFoundException.java
    └── db/
        └── DatabaseExceptionTranslator.java

src/main/resources/
├── application.yml
└── db/
    └── migration/
        └── V1__create_tasks_table.sql

docs/
└── sb_task_management.postman_collection.json
```

## Getting Started

### Prerequisites

- Java 25
- PostgreSQL
- Maven (or the included Maven Wrapper)

### 1. Create the Database

Create the development database in PostgreSQL:

```sql
CREATE DATABASE spring_task_management_dev;
```

Flyway automatically applies the migration scripts and creates the required database schema when the application starts.

### 2. Configure Environment Variables

The application loads environment variables from an optional `.env` file in the project root.

Create a `.env` file:

```properties
DB_USERNAME=your_postgres_username
DB_PASSWORD=your_postgres_password
```

### 3. Run the Application

**Windows:**

```powershell
mvnw.cmd spring-boot:run
```

**macOS / Linux:**

```bash
./mvnw spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## Configuration

The application uses the following configuration:

| Setting             | Value                                                         |
| ------------------- | ------------------------------------------------------------- |
| Database            | `spring_task_management_dev`                                  |
| Database URL        | `jdbc:postgresql://localhost:5432/spring_task_management_dev` |
| Credentials         | Loaded from `.env`                                            |
| Hibernate DDL       | `validate`                                                    |
| Schema Management   | Flyway                                                        |
| SQL Logging         | Enabled                                                       |
| Application Logging | `com.doj0` at `DEBUG`                                         |

Hibernate validates the database schema against the entity mappings, while Flyway manages schema creation and subsequent migrations.

## Database Schema

**Table:** `tasks`

| Column        | Type         | Constraints                              |
| ------------- | ------------ | ---------------------------------------- |
| `id`          | UUID         | Primary key, `gen_random_uuid()` default |
| `title`       | VARCHAR(150) | NOT NULL                                 |
| `description` | TEXT         | Nullable                                 |
| `priority`    | VARCHAR(20)  | NOT NULL, CHECK constraint               |
| `status`      | VARCHAR(20)  | NOT NULL, CHECK constraint               |
| `due_date`    | DATE         | Nullable                                 |
| `created_at`  | TIMESTAMPTZ  | NOT NULL, defaults to `now()`            |
| `updated_at`  | TIMESTAMPTZ  | NOT NULL, defaults to `now()`            |

Priority and status values are constrained at the database level to prevent invalid enum values from being persisted.

## API Reference

**Base URL:**

```text
http://localhost:8080/api/v1/tasks
```

### Endpoints

| Method | Endpoint             | Description                           | Status |
| ------ | -------------------- | ------------------------------------- | ------ |
| GET    | `/api/v1/tasks`      | Retrieve filtered and paginated tasks | 200    |
| GET    | `/api/v1/tasks/all`  | Retrieve all tasks                    | 200    |
| GET    | `/api/v1/tasks/{id}` | Retrieve a task by UUID               | 200    |
| POST   | `/api/v1/tasks`      | Create a task                         | 201    |
| PUT    | `/api/v1/tasks/{id}` | Update a task                         | 200    |
| DELETE | `/api/v1/tasks/{id}` | Delete a task                         | 204    |

### Create a Task

`POST /api/v1/tasks`

**Request Body:**

```json
{
  "title": "Learn Spring Boot",
  "description": "Study Spring Data JPA and REST API development",
  "priority": "HIGH",
  "dueDate": "2026-12-21"
}
```

**Validation Rules:**

| Field         | Validation                       | Default   |
| ------------- | -------------------------------- | --------- |
| `title`       | Required, 2–150 characters       | —         |
| `description` | Optional, maximum 500 characters | `null`    |
| `priority`    | Valid priority enum              | `LOW`     |
| `status`      | Valid status enum                | `PENDING` |
| `dueDate`     | Today or a future date           | `null`    |

### Update a Task

`PUT /api/v1/tasks/{id}`

**Request Body:**

```json
{
  "title": "Learn Spring Boot (Updated)",
  "description": "Practice JPA, specifications, and testing",
  "priority": "URGENT",
  "status": "IN_PROGRESS",
  "dueDate": "2026-12-21"
}
```

**Validation Rules:**

| Field         | Validation                       |
| ------------- | -------------------------------- |
| `title`       | Required, 2–150 characters       |
| `description` | Optional, maximum 500 characters |
| `priority`    | Required, valid priority enum    |
| `status`      | Required, valid status enum      |
| `dueDate`     | Today or a future date           |

### Search, Filtering, Sorting, and Pagination

`GET /api/v1/tasks`

| Parameter     | Type           | Default      | Description                                          |
| ------------- | -------------- | ------------ | ---------------------------------------------------- |
| `keyword`     | String         | —            | Case-insensitive search across title and description |
| `priority`    | TaskPriority   | —            | Filter by priority                                   |
| `status`      | TaskStatus     | —            | Filter by status                                     |
| `dueDateFrom` | LocalDate      | —            | Minimum due date (inclusive)                         |
| `dueDateTo`   | LocalDate      | —            | Maximum due date (inclusive)                         |
| `sortBy`      | TaskSortField  | `CREATED_AT` | Sort field: `TITLE`, `DUE_DATE`, `CREATED_AT`        |
| `direction`   | Sort.Direction | `DESC`       | Sort direction: `ASC`, `DESC`                        |
| `page`        | Integer        | `0`          | Zero-based page index                                |
| `size`        | Integer        | `10`         | Number of records per page                           |

**Example Request:**

```http
GET /api/v1/tasks?keyword=spring&status=PENDING&priority=HIGH&sortBy=DUE_DATE&direction=ASC&page=0&size=20
```

**Paginated Response:**

The endpoint returns a Spring Data `Page<TaskResponse>` containing the requested records and pagination metadata.

```json
{
  "content": [
    {
      "id": "0098df87-caa7-4ceb-96cf-2ee2f9881793",
      "title": "Learn Spring Boot",
      "description": "Study Spring Data JPA",
      "priority": "HIGH",
      "status": "PENDING",
      "dueDate": "2026-12-21",
      "createdAt": "2026-12-17T04:05:15.022Z",
      "updatedAt": "2026-12-17T04:05:15.022Z"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "number": 0,
  "size": 20,
  "first": true,
  "last": true
}
```

## Error Handling

The API uses centralized exception handling to return a consistent error response structure.

**Example Error Response:**

```json
{
  "timestamp": "2026-12-17T04:05:15.022",
  "status": 404,
  "error": "Not Found",
  "message": "Task not found",
  "path": "/api/v1/tasks/0098df87-caa7-4ceb-96cf-2ee2f9881793"
}
```

**Handled Exceptions:**

| Scenario                      | HTTP Status     | Description                                      |
| ----------------------------- | --------------- | ------------------------------------------------ |
| Task not found                | 404 Not Found   | Requested task does not exist                    |
| Request validation failure    | 400 Bad Request | Invalid request fields with descriptive messages |
| Database constraint violation | 400 Bad Request | Translated database constraint error             |

## Testing

### Manual Testing

A Postman collection is included in:

```text
docs/sb_task_management.postman_collection.json
```

It contains requests for the available task management endpoints.

### Automated Testing

Run the test suite using the Maven Wrapper:

**Windows:**

```powershell
mvnw.cmd test
```

**macOS / Linux:**

```bash
./mvnw test
```

**Note:** `TaskManagementApiApplicationTests` starts the full Spring application context and requires the configured PostgreSQL database to be available.

## Building

Build the application:

**Windows:**

```powershell
mvnw.cmd clean package
```

**macOS / Linux:**

```bash
./mvnw clean package
```

The executable JAR is generated in the `target/` directory.

## Implementation Notes

- Database schema changes are managed through versioned Flyway migrations.
- Hibernate uses schema validation rather than automatically modifying database tables.
- Task identifiers are UUIDs generated using the database column default.
- Dynamic filtering is implemented using Spring Data JPA Specifications.
- PostgreSQL constraints provide an additional layer of data integrity beyond application-level validation.
