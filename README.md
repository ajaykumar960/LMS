# Library Management System (LMS)

A simple full-stack Library Management System built with Spring Boot (Java), H2 (SQL), and a minimal static frontend (HTML/CSS/JS).

This project provides CRUD for books and members, and basic loan/return functionality via REST endpoints. A small single-page UI is served from `src/main/resources/static`.

## What I added
- Backend: JPA entities (`Book`, `Member`, `Loan`), Spring Data repositories, services and REST controller (`/api`).
- Database: H2 in-memory database with sample `data.sql` (books and members).
- Frontend: `src/main/resources/static/index.html`, `styles.css`, `app.js` (simple single-page UI).
- Configuration: `src/main/resources/application.properties` configured for H2 and JPA.
- Build: `build.gradle` updated to include `spring-boot-starter-data-jpa` and `com.h2database:h2`.

## Prerequisites
- Java 17 (configured via Gradle toolchain in `build.gradle`).
- Gradle wrapper is included; you can use the included `gradlew.bat` on Windows.

## Build and run (Windows - cmd or PowerShell)
From the project root (`c:\Users\shubham\Desktop\LMS`) run:

Windows (cmd):
```bat
.\gradlew.bat clean build --no-daemon --console=plain
.\gradlew.bat bootRun
```

PowerShell (equivalent):
```powershell
& .\gradlew.bat clean build --no-daemon --console=plain
& .\gradlew.bat bootRun
```

The application starts on port `8080` by default. Open the UI at:

  http://localhost:8080/

## H2 Console
To inspect the in-memory database, open the H2 console at:

  http://localhost:8080/h2-console

Use these settings:
- JDBC URL: `jdbc:h2:mem:lmsdb`
- User: `sa`
- Password: (leave empty)

## REST API (examples)
- GET all books: `GET /api/books`
- Search books: `GET /api/books?q=searchTerm`
- Create book: `POST /api/books` with JSON `{ "title":"...", "author":"...", "isbn":"..." }`
- Update book: `PUT /api/books/{id}`
- Delete book: `DELETE /api/books/{id}`

- GET members: `GET /api/members`
- Create member: `POST /api/members` with JSON `{ "name":"...", "email":"..." }`

- List active loans: `GET /api/loans`
- Checkout book: `POST /api/loans/checkout?bookId={bookId}&memberId={memberId}`
- Return loan: `PUT /api/loans/{loanId}/return`

## Sample data
A `data.sql` is loaded at startup and inserts a few sample books and members (see `src/main/resources/data.sql`).

## Troubleshooting
- If your IDE shows unresolved Spring/JPA classes, refresh the Gradle project or run the build once so dependencies download:

```bat
.\gradlew.bat build --refresh-dependencies
```

- If you hit compile errors during `gradlew build`, copy the Gradle error output here and I will help resolve them.

## Next improvements (suggestions)
- Add DTOs and request validation (Spring `@Valid`).
- Add global exception handling (`@ControllerAdvice`).
- Add authentication/authorization (Spring Security) for librarian/member roles.
- Improve frontend (book/member forms, modal member selection for checkout).
- Add unit and integration tests for services and controllers.

---

If you want, I can now: run the build and fix any compile errors, add validation, or improve the frontend UX. Which would you like next?
