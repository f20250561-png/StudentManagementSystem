# Student Management System

A desktop-based Student Management System developed using **Java Swing**, **SQLite**, and **Maven**. The application provides an interface for managing student records, teacher records, academic marks, attendance, and report cards.

## Features

- **Admin Login:** Secure login screen for accessing the application.
- **Dashboard:** Displays student and teacher statistics, grade distribution, and student performance.
- **Student Management:** Add, view, search, update, and delete student records.
- **Teacher Management:** Add, view, search, update, and delete teacher records.
- **Marks Management:** Record, update, view, and delete subject-wise marks.
- **Grade Calculation:** Automatically calculates percentages, grades, and pass/fail results.
- **Report Card Generation:** Generates academic report cards and saves them as text files.
- **Attendance Management:** Mark students present or absent, view attendance history, and calculate attendance percentages.
- **Database Storage:** Stores records using an SQLite database.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| SQLite | Database management |
| JDBC | Database connectivity |
| Maven | Project build and dependency management |
| FlatLaf | Modern GUI appearance |
| JUnit 5 | Testing |

## Object-Oriented Programming Concepts

The project demonstrates:

- **Inheritance:** `Student` and `Teacher` inherit from the abstract `Person` class.
- **Abstraction:** The `Person` class defines common properties and an abstract `getRole()` method.
- **Encapsulation:** Model classes use private fields with getters and setters.
- **Interfaces:** `GradeCalculable` and `ReportGeneratable` define required behaviours.
- **Method Overriding:** Subclasses implement their own `getRole()` method.
- **Method Overloading:** Grade calculation supports different input types.
- **Exception Handling:** Handles invalid inputs and database-related errors.
- **File Handling:** Saves generated report cards to text files.

## Project Structure

```text
StudentManagementSystem/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/sms/
        │       ├── Main.java
        │       ├── database/
        │       ├── gui/
        │       ├── interfaces/
        │       ├── models/
        │       ├── services/
        │       └── utils/
        └── resources/
```

## Login Credentials

For demonstration purposes:

- **Username:** `admin`
- **Password:** `admin123`

## How to Run

### Requirements

- Java Development Kit (JDK) 21 or later
- Apache Maven 3.10 or later

### Build the Project

Clone the repository:

```bash
git clone https://github.com/f20250561-png/StudentManagementSystem.git
cd StudentManagementSystem
```

Build the executable JAR:

```bash
mvn clean package
```

Run the application:

```bash
java -jar target/student-management-system-1.0-SNAPSHOT.jar
```

The SQLite database file `student_management.db` is created automatically when the application starts.

## Testing

The project includes test-related Java classes for student services, teacher services, marks services, and report card functionality.

The application has also been manually tested for login, dashboard navigation, CRUD operations, marks management, attendance management, and report card generation.

## Future Enhancements

- Role-based access for administrators and teachers.
- Export report cards to PDF.
- Advanced search and filtering.
- Improved analytics and performance reports.
- Backup and restore functionality.

## Author

Developed as an academic Java project.

