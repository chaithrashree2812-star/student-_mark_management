# StudentHub — Student Mark Management System

A Spring Boot 3.3.5 + Java 17 application with a responsive Charcoal & Electric Blue dashboard.

## Included features

- Dashboard with record count, highest/lowest marks, class average, pass rate, top performers and charts.
- Add and edit student examination records with required-field validation.
- Automatic grade display (A+ 90–100, A 80–89, B 70–79, C 60–69, D 50–59, F 0–49).
- Search, grade filtering, sorting, delete and CSV export.
- Subject overview calculated from saved records.
- Analytics, ranked results, pass/fail summaries and printable reports.
- REST API backed by Spring Data JPA.
- H2 default profile for a quick first run; optional MySQL profile for persistent local data.
- Responsive layout and larger, high-visibility typography.

> Data model note: one saved row represents one student's result for one subject and exam date. The existing backend stores student name, subject, marks and exam date. The Subjects page summarizes the subjects already present in those rows; it is not a separate subject-master CRUD module.

## Requirements

- JDK 17 or later
- Maven 3.6+
- MySQL 8 only if you choose the MySQL profile

## Run in Eclipse / STS

1. Extract the ZIP.
2. Select **File → Import → Maven → Existing Maven Projects**.
3. Choose the extracted `student-mark-management-fixed` folder.
4. Finish the import and allow Maven dependencies to download.
5. Open `src/main/java/com/studentmarks/StudentMarkApplication.java`.
6. Run it as **Java Application** or **Spring Boot App**.
7. Open **http://localhost:8080/**.

## Run from Windows terminal

Open a terminal in the project folder and run:

```bat
mvn spring-boot:run
```

Then open `http://localhost:8080/`.

## Database configuration

### Default: H2 (quick start)

The default profile uses an in-memory H2 database. It is suitable for trying the application without installing MySQL. Data is reset when the application stops. H2 console: `http://localhost:8080/h2-console` with JDBC URL `jdbc:h2:mem:studentmarks`, username `sa`, and a blank password.

### Optional: MySQL (persistent data)

1. Start MySQL Server.
2. Create database `student_marks` (the JDBC URL also requests automatic creation if permitted).
3. Open `src/main/resources/application-mysql.properties`.
4. Set `spring.datasource.username` and `spring.datasource.password` to your own local MySQL credentials. Do not publish real credentials.
5. In Eclipse, open **Run Configurations → Arguments → Program arguments** and add:

```text
--spring.profiles.active=mysql
```

6. Run the application and open `http://localhost:8080/`.

## REST endpoints

- `POST /api/v1/marks` — add a record (201)
- `GET /api/v1/marks` — list records
- `GET /api/v1/marks/{studentId}` — get one record
- `PUT /api/v1/marks/{studentId}` — update a record
- `DELETE /api/v1/marks/{studentId}` — delete a record (204)
- `GET /api/v1/marks/reports/threshold?minMarks=40`
- `GET /api/v1/marks/reports/subject?subject=Mathematics`
- `GET /api/v1/marks/reports/top?limit=3`

Example request body:

```json
{"studentName":"Asha Rao","subject":"Mathematics","marks":92,"examDate":"2026-11-30"}
```

## Important

The browser dashboard loads Bootstrap, Bootstrap Icons and Chart.js from public CDNs, so those visual libraries require an internet connection in the browser. The Spring Boot application and database run locally. Build execution could not be verified in the generation environment because Maven is not installed there; import with Maven in Eclipse or run `mvn spring-boot:run` on your computer.


Demo -link:https://student-mark-management-production-6132c1fc.up.railway.app/




