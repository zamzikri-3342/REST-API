# Employee REST API (Java Servlet + MySQL)

A learning project: a small REST API built with plain Java Servlets, JDBC and Gson (no framework). It reads employees from MySQL and returns JSON. A JSP page calls the API with JavaScript `fetch()`.

```
employee.jsp ──HTTP/JSON──► EmployeeServlet ──► EmployeeDAO ──JDBC──► MySQL
```

## Endpoints

Base URL: `http://localhost:8080/REST_API_Demo2`

| Method | Endpoint | Success | Errors |
|---|---|---|---|
| GET | `/api/employees` | `200` – list of employees | `500` |
| GET | `/api/employees/{id}` | `200` – one employee | `400` invalid id, `404` not found, `500` |

## REST Principles Applied

- **Client–Server** – JSP page and servlet talk only via HTTP + JSON
- **Stateless** – no sessions
- **Cacheable** – list endpoint sends `Cache-Control: max-age=60`
- **Uniform Interface** – noun URLs, HTTP methods, JSON, proper status codes
- **Layered System** – client only knows the URL

## Tech Stack

Java 17 · Servlet 4.0 (`javax.servlet`) · Tomcat 9 · MySQL + Connector/J · Gson · Maven

> Use **Tomcat 9**. Tomcat 10+ uses `jakarta.servlet`, so this servlet won't load.

## Setup

1. **Database**

   ```sql
   CREATE DATABASE hr_practice;
   USE hr_practice;
   CREATE TABLE employees (
       emp_id     INT PRIMARY KEY AUTO_INCREMENT,
       first_name VARCHAR(50) NOT NULL,
       gender     ENUM('M', 'F')
   );
   INSERT INTO employees (first_name, gender) VALUES ('Ahmad','M'), ('Siti','F'), ('Lim','M');
   ```
