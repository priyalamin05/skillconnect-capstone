# SkillConnect – Full-Stack Course Management Platform

SkillConnect is a moderate-level full-stack capstone application. Students can register, sign in, browse and search training courses, enroll, and view their enrollments. Administrators can manage courses.

## Technology
- Frontend: React, Vite, React Router, Axios
- Backend: Java 17+, Spring Boot, Spring Web, Spring Data JPA, Bean Validation
- Database: MySQL
- Testing: JUnit 5, Mockito, Spring Boot Test
- Service communication: Enrollment Service calls Course Service using `RestClient`

## Project structure
```text
skillconnect-capstone/
├── skillconnect-frontend/
├── course-service/       # port 8081
├── enrollment-service/   # port 8082
├── authentication and enrollment/         # port 8083
├── database/schema.sql
├── screenshots/
└── README.md
```

## Prerequisites
- JDK 17 or later
- Node.js 18 or later and npm
- MySQL 8+
- Maven 3.8+ (or import each backend folder into an IDE with Maven support)

## 1. Database setup
Run `database/schema.sql` in MySQL Workbench. The script creates `skillconnect_db` and sample courses. It also inserts demo accounts:
- Student: `student@skillconnect.com` / `student123`
- Admin: `admin@skillconnect.com` / `admin123`

These are demonstration credentials only. The sample application stores demo passwords as plain text to keep the training exercise simple; do not use this approach in production.

## 2. Configure database credentials
In each backend service, edit:
`src/main/resources/application.properties`
Set `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials. The default password is blank.

## 3. Start backend services
Open three terminals from the repository root:

```bash
cd course-service
mvn spring-boot:run
```
```bash
cd enrollment-service
mvn spring-boot:run
```
```bash
cd auth-service
mvn spring-boot:run
```

Services:
- Course Service: http://localhost:8081
- Enrollment Service: http://localhost:8082
- Auth Service: http://localhost:8083

## 4. Start React frontend
```bash
cd skillconnect-frontend
npm install
npm run dev
```
Open the Vite URL shown in the terminal (normally http://localhost:5173).

## Demo flow
1. Sign in with the student demo account.
2. Browse/search courses, open a course, enroll, and view My Enrollments.
3. Sign out and sign in with the admin demo account.
4. Add, edit, and delete a sample course.

## API documentation

### Auth Service (8083)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a student |
| POST | `/api/auth/login` | Login and return user identity/role |

### Course Service (8081)
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/courses` | List all courses |
| GET | `/api/courses/{id}` | Get course details |
| GET | `/api/courses/search?keyword=React` | Search title/category |
| POST | `/api/courses` | Create course (send `X-User-Role: ADMIN`) |
| PUT | `/api/courses/{id}` | Update course (send `X-User-Role: ADMIN`) |
| DELETE | `/api/courses/{id}` | Delete course (send `X-User-Role: ADMIN`) |

### Enrollment Service (8082)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/enrollments` | Enroll using `{ "studentId": 1, "courseId": 1 }` |
| GET | `/api/enrollments/student/{studentId}` | List a student's enrollments |

## Tests
Run from each backend folder:
```bash
mvn test
```
The Course, Enrollment and Auth services each include JUnit/Mockito controller tests. Enrollment tests cover duplicate enrollment and missing-course handling.

## Important implementation note
This is an educational capstone implementation of the stated requirements, not a production security design. The UI keeps the returned user identity in browser local storage, and admin API operations use a role header for demonstration. For production, add hashed passwords, JWT/session authentication, server-side authorization, HTTPS, stronger validation and secret management.

## Screenshots
Capture the six required screenshots after running the application and save them in `screenshots/` using the names listed in `screenshots/README.md`. Screenshots are intentionally not fabricated or included as if they were captured from a running application.

