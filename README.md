# Student Management System

A comprehensive Java-based Student Management System built with Swing for desktop applications and MySQL for data storage. This system provides functionality for managing students, courses, classes, enrollments, attendance, examinations, payments, and reports.

## Features

- **Student Management**: Register, update, and manage student information
- **Course Management**: Create and manage academic courses
- **Class Management**: Organize classes with assigned teachers and capacity limits
- **Enrollment System**: Handle student course enrollments
- **Attendance Tracking**: Record and monitor student attendance
- **Examination Management**: Create exams and record student results
- **Payment Processing**: Track tuition and other fees
- **Reports Dashboard**: View statistics and recent activities

## Technologies Used

- **Programming Language**: Java (JDK 8+)
- **Database**: MySQL 5.7+
- **GUI Framework**: Java Swing
- **Connector**: MySQL JDBC Connector

## Database Setup

1. Install MySQL Server
2. Run the SQL script to create the database:
   ```sql
   source sql/student_management_system.sql
   ```

3. Configure database connection in `src/database/AppConfig.java` or update the default values in `src/database/DatabaseConnection.java`

## Project Structure

```
student-management-system/
├── src/
│   ├── forms/          # GUI forms (Dashboard, Student, Course, etc.)
│   ├── database/       # Database connection and helper classes
│   └── models/         # Data models and UI theme
├── sql/               # Database schema and stored procedures
├── lib/               # External libraries (JDBC connector)
└── README.md
```

## Running the Application

1. Open the project in NetBeans IDE
2. Build and run the project (F6)
3. Login with default credentials:
   - Username: `admin`
   - Password: `admin123`

## Screenshots

The system includes:
- Main Dashboard with overview cards
- Student management form
- Course and class management
- Attendance tracking
- Examination and result management
- Payment recording
- Comprehensive reports

## License

This project is open source and available under the MIT License.

## Author

Developed as an academic project for student management in educational institutions.
