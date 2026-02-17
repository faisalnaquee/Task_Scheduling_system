# Task Scheduling System (Java + JDBC + PostgreSQL)

Implements the scheduling rules from the provided problem statement:

- Work week: **Monday to Friday** (5 days)
- Capacity: **max 5 projects/week**, **max 1 project/day**
- Each project takes **1 working day**
- Each project has a **deadline (working days from Monday)** and a **revenue**
- If completed after its deadline, revenue is **lost**
- Goal: **select + schedule projects to maximize total revenue**

This is the classic **Job Sequencing with Deadlines** problem.

## Tech stack

- Java 17+
- Spring Boot (REST)
- JDBC (Spring `JdbcTemplate`)
- PostgreSQL
- Simple UI: static `index.html` (no separate frontend build)

## Database setup (PostgreSQL)

Create a database and user (example):

```sql
CREATE DATABASE task_scheduling;
CREATE USER task_user WITH PASSWORD 'task_pass';
GRANT ALL PRIVILEGES ON DATABASE task_scheduling TO task_user;
```

Spring Boot will run `src/main/resources/schema.sql` on startup to create tables.

## Configure DB connection

Edit:

- `src/main/resources/application.properties`

## Run

```bash
mvn spring-boot:run
```

Open the UI:

- `http://localhost:8080/`

## API

- `POST /api/projects` add a project
- `GET /api/projects` list projects
- `GET /api/schedule` generate optimal weekly schedule (Mon–Fri)

