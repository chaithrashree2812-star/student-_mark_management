# StudentHub – Student Mark Management System

<img width="1917" height="957" alt="image" src="https://github.com/user-attachments/assets/7dbe9f99-9bb2-45e0-865d-fb88f4e33fce" />



A web-based **Student Mark Management System** developed using Spring Boot 3.3.5 and Java 17. StudentHub provides a responsive dashboard to manage student examination records, calculate grades, analyze academic performance, and generate reports.

🚀 **Live Demo:** [Student Mark Management System](https://student-mark-management-production-6132c1fc.up.railway.app/)

## 📌 Project Overview

StudentHub is designed to simplify student academic record management through an interactive dashboard. It allows users to add, update, search, filter, and delete student marks while providing useful academic insights through charts and reports.

## ✨ Key Features

- **Dashboard:** View total records, highest marks, lowest marks, class average, and pass percentage.
- **Student Management:** Add, edit, and delete student examination records.
- **Automatic Grading:** Automatically calculate grades based on marks.
- **Search & Filter:** Search students and filter results by grade.
- **Sorting:** Organize student records based on available fields.
- **Analytics:** Visualize student performance using charts.
- **Subject Overview:** View subject-wise performance summaries.
- **Reports:** Generate ranked results, pass/fail summaries, and printable reports.
- **CSV Export:** Export student examination records.
- **Responsive Design:** Access the dashboard on desktop, tablet, and mobile devices.
- **REST API:** Manage student records using Spring Boot REST endpoints.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot 3.3.5 | Backend framework |
| Spring Data JPA | Database operations |
| HTML5 | Frontend structure |
| CSS3 | Styling |
| Bootstrap 5 | Responsive UI |
| JavaScript | Frontend functionality |
| Chart.js | Data visualization |
| H2 Database | Default database |
| MySQL 8 | Optional persistent database |
| Maven | Dependency management |
| Docker | Application containerization |
| Railway | Cloud deployment |
| Git & GitHub | Version control |

## 🎓 Grade Calculation

The system automatically assigns grades based on student marks.

| Marks | Grade |
|---|---|
| 90–100 | A+ |
| 80–89 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| 0–49 | F |

## 📂 Project Structure

```text
student-mark-management/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── studentmarks/
│       │           ├── controller/
│       │           ├── service/
│       │           ├── repository/
│       │           ├── entity/
│       │           └── StudentMarkApplication.java
│       │
│       └── resources/
│           ├── static/
│           │   ├── index.html
│           │   ├── css/
│           │   └── js/
│           └── application.properties
│
├── Dockerfile
├── .dockerignore
├── .gitignore
├── pom.xml
├── render.yaml
└── README.md
```

## ⚙️ Requirements

- JDK 17 or later
- Maven 3.6+
- Eclipse IDE or Spring Tool Suite (STS)
- MySQL 8 (optional)

## 🚀 Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/chaithrashree2812-star/student_mark_management.git
```

### 2. Open the Project

- Open Eclipse or Spring Tool Suite.
- Select File → Import.
- Choose Existing Maven Projects.
- Select the cloned project folder.
- Click Finish.
- Wait for Maven dependencies to download.

### 3. Run the Application

Open the project terminal and execute:

```bash
mvn spring-boot:run
```

### 4. Open the Application

Visit:

http://localhost:8080/

## 🗄️ Database Configuration

### Default Database – H2

The application uses an in-memory H2 database for quick setup.

- Database: H2
- JDBC URL: `jdbc:h2:mem:studentmarks`
- Username: `sa`
- Password: Blank

### Optional Database – MySQL

To use MySQL:

1. Start MySQL Server.
2. Create a database named `student_marks`.
3. Configure your MySQL username and password in the MySQL properties file.
4. Activate the MySQL profile.

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

**Note:** Never upload actual database passwords or sensitive credentials to GitHub.

## 🔗 REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/marks` | Add student marks |
| GET | `/api/v1/marks` | Retrieve all records |
| GET | `/api/v1/marks/{studentId}` | Retrieve a student record |
| PUT | `/api/v1/marks/{studentId}` | Update a student record |
| DELETE | `/api/v1/marks/{studentId}` | Delete a student record |
| GET | `/api/v1/marks/reports/threshold?minMarks=40` | Threshold report |
| GET | `/api/v1/marks/reports/subject?subject=Mathematics` | Subject report |
| GET | `/api/v1/marks/reports/top?limit=3` | Top student results |

### Example JSON Request

```json
{
  "studentName": "Asha Rao",
  "subject": "Mathematics",
  "marks": 92,
  "examDate": "2026-11-30"
}
```

## ☁️ Deployment

The application is deployed using Railway.

**Live Application:**  
https://student-mark-management-production-6132c1fc.up.railway.app/

Deployment technologies:
- Docker
- Spring Boot
- Railway Cloud Platform

## 🎯 Project Objective

The main objective of StudentHub is to simplify academic record management, reduce manual calculations, improve accessibility to student performance information, and provide a centralized platform for managing examination results.

## 👩‍💻 Developer

**Chaithra Shree B V**

Computer Science and Engineering

GitHub: [chaithrashree2812-star](https://github.com/chaithrashree2812-star)

---



