# Student Records (Java Swing + PostgreSQL)

A desktop Java Swing application for managing student records (`id`, `student_code`, `full_name`, `email`, `gpa`, `created_at`) using a layered architecture and JDBC connectivity to PostgreSQL.

## Architecture

- `src/ui/StudentAppFrame.java`: Swing interface with CRUD operations (`Add`, `Update`, `Delete`, `Search`, `Refresh`, `Clear`) and table selection sync.
- `src/service/StudentService.java`: Business logic and validation layer.
- `src/dao/StudentDao.java`: JDBC data access queries and parameter binding.
- `src/db/DatabaseConnection.java`: Connection management loaded from `config.properties`.
- `src/model/Student.java`: Entity model for student fields.

## PostgreSQL Setup

Create the database and table:

```sql
CREATE DATABASE student_records_db;

\c student_records_db

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    student_code VARCHAR(32) UNIQUE NOT NULL,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    gpa NUMERIC(3, 2) CHECK (gpa >= 0.00 AND gpa <= 4.00),
    created_
    at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```
## Configuration Setup

Create a config.properties file in the project root

```
db.url=jdbc:postgresql://localhost:5432/student_records_db
db.user=postgres
db.password=your_password_here
```

## Running in Eclipse 
1.Importe the project into Eclipse IDE.<br>
 2.Add the PostgresSQL JDBC driver JAR(postgresql-*.jar)to the project Classpath/Referenced Libraries.<br>
3.Run src/ui/StudentAppFrame.java.
