# CodeTrack – Java Coding Practice Tracker

CodeTrack is a web-based application developed to help students organize and track their coding practice in one place.

## Features

- **User Authentication:** Register and log in securely.
- **Topic Tracking:** Explore and organize coding problems across 13 topics.
- **Problem Management:** Add, update, view, and delete coding problems.
- **Progress Tracking:** Monitor solved and attempted problems.
- **Revision Tracker:** Schedule revisions and mark them as completed.
- **Daily Coding Activity:** Record daily problem-solving activity.
- **Dashboard:** View coding statistics and overall progress.

## Technologies Used

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- Maven

**Frontend**
- HTML
- CSS
- JavaScript

**Database**
- MySQL

## Project Structure

```text
CodeTrack/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/codetrack/codetrack/
│       └── resources/
│           ├── static/
│           └── application.properties
├── pom.xml
└── README.md
```

## How to Run the Project

1. Install Java, MySQL, and Maven (or use the included Maven wrapper).
2. Create a MySQL database named `codetrack`.
3. Configure your database credentials using the `DB_PASSWORD` environment variable.
4. Open the project folder in VS Code.
5. Run the application:

```bash
.\mvnw.cmd spring-boot:run
```

6. Open `http://localhost:8080` in your browser.

## Learning Outcome

This project helped me gain practical experience in Java, Spring Boot, MySQL, REST APIs, frontend development, and full-stack application development.

## Author

Developed as a personal learning project by a Computer Science and Engineering student.
## Screenshots

### Login Page
![Login Page](screenshots/login.png)

### Dashboard
![Dashboard](screenshots/dashboard.png)

### Coding Problems
![Coding Problems](screenshots/problems.png)

### Revision Tracker
![Revision Tracker](screenshots/revision.png)

### Daily Coding Activity
![Daily Coding Activity](screenshots/daily-activity.png)