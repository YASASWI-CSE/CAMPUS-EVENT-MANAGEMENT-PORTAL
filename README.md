# Campus Event Management Portal

A web-based application designed to simplify college event management by providing a centralized platform for administrators to manage events and students to explore and register for them.

## About the Project

The Campus Event Management Portal aims to reduce the confusion caused by managing college events through multiple emails and messages.

The application provides separate access for administrators and students, making event management and student registration easier and more organized.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend framework |
| Spring MVC | Web application handling |
| Thymeleaf | Frontend page rendering |
| HTML & CSS | User interface |
| MySQL | Database |
| Maven | Dependency management |
| Eclipse IDE | Development environment |

## Key Features

### Admin Module
- Admin login and authentication.
- Add and manage college events.
- Maintain event information such as name, date and venue.

### Student Module
- Student login.
- View available college events.
- Register for events.
- Participate in college activities.

### Database Management
- MySQL database integration.
- Store event details.
- Maintain student registration records.
- Manage relationships between events and registrations.

## Project Structure

```text
CampusEventManagement/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/demo/
│       │       ├── CampusEventManagementApplication.java
│       │       ├── controller/
│       │       ├── model/
│       │       ├── repository/
│       │       └── service/
│       │
│       └── resources/
│           ├── templates/
│           ├── static/
│           └── application.properties
│
├── pom.xml
└── README.md
```

*Note: The structure above represents the intended organization; adjust folder names to match your actual project.*

## Prerequisites

Make sure you have the following installed:

- Java JDK
- Eclipse IDE
- MySQL Server
- Maven
- Git

## How to Run the Project

**1. Clone the repository**

```bash
git clone https://github.com/YASASWI-CSE/CAMPUS-EVENT-MANAGEMENT-PORTAL.git
```

**2. Open the project in Eclipse**

- Open Eclipse IDE.
- Select File → Import.
- Choose Existing Maven Projects.
- Browse and select the cloned project.

**3. Configure MySQL**

- Start your MySQL server.
- Create a database named `event`.
- Configure your database username and password in `application.properties`.

**4. Run the application**

- Open `CampusEventManagementApplication.java`.
- Right-click the file.
- Select Run As → Java Application (or Spring Boot App).

**5. Open in your browser**

```text
http://localhost:8080
```

## Database

The application uses MySQL to store:

- Event information.
- Student registration details.
- Event and registration relationships.

## Future Enhancements

- Email notifications for registered students.
- Event search and filtering.
- Event attendance tracking.
- Admin dashboard with event statistics.
- Improved authentication and security.

## Developer

**Maddi Yasaswi**

- GitHub: [YASASWI-CSE](https://github.com/YASASWI-CSE)
- Project Repository: [Campus Event Management Portal](https://github.com/YASASWI-CSE/CAMPUS-EVENT-MANAGEMENT-PORTAL)

---

If you find this project useful, feel free to explore the repository!

**Developed as an academic full-stack web development project.**
