# Course Booking System

A concise Spring Boot backend for managing courses, offerings, sessions, teachers, and parent bookings. This repository contains the application code, tests, and a ready-to-import Postman collection for manual API testing.

**Table of Contents**
- Project overview
- Tech stack
- Prerequisites
- Setup & run
- Environment variables
- API documentation
- Database schema overview
- Assumptions
- Concurrency handling
- Timezone handling
- Development & testing
- Postman

## Project overview

The Course Booking System provides endpoints to create and manage courses, offerings (a course taught by a teacher), sessions for offerings, teacher records, and parent bookings for offerings.

## Tech stack

- Java 17+
- Spring Boot
- Spring Data JPA (Hibernate)
- Maven
- MySQL

## Prerequisites

- Java 17 
- Maven 3.6+

## Setup & run

1. Build the project:

```bash
cd CourseBookingSystem
mvn clean package
```

2. Run the application:

```bash
mvn spring-boot:run
```

The app defaults to `http://localhost:8888` (see `src/main/resources/application.properties`).

## Environment variables

You can configure the application using Spring Boot properties or environment variables. Common variables:

- `SPRING_DATASOURCE_URL` — JDBC URL (e.g. `jdbc:h2:mem:testdb` or `jdbc:mysql://localhost:3306/cbs`)
- `SPRING_DATASOURCE_USERNAME` — DB username
- `SPRING_DATASOURCE_PASSWORD` — DB password
- `SPRING_JPA_HIBERNATE_DDL_AUTO` — Schema strategy (`update`, `validate`, `create`, `create-drop`)
- `SERVER_PORT` — port to run the app (default 8888)

Tip: You can also edit `src/main/resources/application.properties` directly for quick local runs.

## API documentation

Base URL: `http://localhost:8888`

Endpoints (brief):

- Teachers
  - `GET /teachers` — list all teachers
  - `GET /teachers/{id}` — get teacher by id
  - `POST /teachers` — create teacher
    - Body: `{ "name": "...", "email": "...", "timezone": "Continent/City" }`
  - `PUT /teachers/{id}` — update teacher (full Teacher object)
  - `GET /teachers/{teacherId}/offerings` — list offerings (with sessions) for a teacher

- Courses
  - `GET /courses`
  - `GET /courses/{id}`
  - `POST /courses` — Body: `{ "title":"...", "description":"..." }`
  - `PUT /courses/{id}`

- Offerings & Sessions
  - `GET /offerings` — list offerings with sessions
  - `POST /offerings` — Body: `{ "courseId":1, "teacherId":1, "title":"..." }`
  - `POST /offerings/{offeringId}/addSessions` — Body: `{ "sessions": [{ "startTime":"ISO-8601", "endTime":"ISO-8601" }, ...] }`
  - `GET /offerings/{offeringId}/sessions`

- Parent bookings
  - `POST /parent/bookings` — Body: `{ "parentId":1, "offeringId":1 }` — returns `ApiResponse<Booking>`
  - `GET /parent/{parentId}/bookings`

For an importable collection, see `CourseBookingSystem.postman_collection.json` in repository root.

## Database schema overview

High-level entities and important fields:

- `Teacher` — `id`, `name`, `email` (unique), `timezone` (IANA tz string)
- `Course` — `id`, `title`, `description`
- `Offering` — `id`, `course_id`, `teacher_id`, `title`, `teacher_timezone`
- `Session` — `id`, `offering_id`, `start_time_utc`, `end_time_utc`
- `Booking` — `id`, `parent_id`, `offering_id`, `status`

Notes: Use `start_time_utc`/`end_time_utc` for session timestamps; teacher timezones are stored on the `Teacher` and duplicated on `Offering.teacher_timezone` for convenience.

## Assumptions

- IDs are numeric (Long) and assigned by the database.
- Time is stored in UTC for sessions; teacher timezone is stored separately.
- Email uniqueness is enforced for teachers.
- No authentication/authorization implemented in this repo — API is unauthenticated.
- No paging implemented on list endpoints; for production, add pagination and filtering.

## Concurrency handling approach

- Booking concurrency: service layer performs existence and capacity checks inside a single transactional operation to avoid lost updates.
- Rely on database constraints (unique indexes / foreign keys) and transactions to maintain consistency.
- For high contention operations (e.g., booking seats for limited-capacity sessions), add optimistic locking (`@Version`) or database-level row locking where required.

## Timezone handling approach

- Input session datetimes should be in ISO-8601. Server converts and stores session times in UTC (`startTimeUtc` / `endTimeUtc`).
- Teacher timezone is saved as an IANA timezone string (e.g., `America/New_York`) and used to present localized session times when needed.
- See `src/main/java/com/cbs/util/TimeUtil.java` for conversion helpers.

## Steps to run locally (detailed)

1. Ensure Java and Maven are installed.
2. (Optional) Configure a DB and set `SPRING_DATASOURCE_*` env vars.
3. Build and run:

```bash
cd CourseBookingSystem
mvn clean package
mvn spring-boot:run
```

4. Import `CourseBookingSystem.postman_collection.json` into Postman and set `baseUrl` to `http://localhost:8888`.

## Development & testing

- Code layout: `src/main/java/com/cbs` (controllers, services, repo, dto, entity)
- Run unit tests with `mvn test`.
- Keep changes small, add unit tests for new behavior, and run the test suite before PRs.

## Postman

File: `CourseBookingSystem.postman_collection.json` — import into Postman, configure `baseUrl`, and execute endpoints.

---

