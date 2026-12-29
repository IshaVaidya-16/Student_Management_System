Student Management System

A full-stack web application developed using Java Spring Boot, React.js, and MySQL to manage student records, departments, and courses efficiently.
The application provides a centralized dashboard where users can perform student CRUD operations, search and filter records, view departments and courses, and monitor dynamic dashboard statistics.

Features
Student Management
Add new student records.
View all student records.
Update existing student information.
Delete student records.
Search students by name.
Filter students by department and course.
Apply combined search and filters.
Pagination with 5 records per page.
Dashboard
Dynamic total student count.
Total department count.
Total course count.
Automatically refresh statistics after adding students.
Department Management
View all departments.
Display department ID, name, and description.
Fetch department records dynamically from the database.
Course Management
View all courses.
Display course ID, name, duration, and fees.
Fetch course records dynamically from the database.
Additional Features
Frontend form validation.
Edit form validation.
Loading and error messages.
Success notifications.
Responsive user interface.
REST API integration.
Global exception handling.
Database relationship management.

Technology Stack
Technology	Purpose
Java	Backend programming
Spring Boot	Backend framework and REST API development
React.js	Frontend development
Vite	Frontend development server and build tool
MySQL	Relational database
Hibernate	Object-relational mapping
Spring Data JPA	Database operations
HTML5	Web page structure
CSS3	Styling and responsive design
JavaScript	Frontend functionality
Maven	Dependency management and build
JUnit	Unit testing
Mockito	Mocking dependencies
MySQL Workbench	Database management

System Architecture

The application follows a three-tier architecture.

1. Presentation Layer
React.js
HTML
CSS
JavaScript

Responsible for displaying the dashboard, forms, tables, navigation, and interacting with backend APIs.

2. Application Layer
Java
Spring Boot
Spring Data JPA
Hibernate

Follows layered architecture:

Controller
Service
Repository
Entity
DTO
Exception Handling
3. Data Layer
MySQL

Stores student, department, and course information.

Application Workflow
User interacts with the React frontend.
React sends HTTP requests using fetch().
Spring Boot Controller receives the request.
Controller calls the Service layer.
Service processes the business logic.
Repository communicates with MySQL through JPA and Hibernate.
Spring Boot returns a JSON response.
React updates the user interface.

Project Structure
text
student-management-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/learning/student_management/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── exception/
│   │   │       ├── repository/
│   │   │       ├── runner/
│   │   │       ├── service/
│   │   │       └── StudentManagementApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/learning/student_management/
│               └── service/
│                   └── StudentServiceTest.java
│
├── frontend/
│   ├── src/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── index.css
│   │   ├── main.jsx
│   │   ├── StudentTable.jsx
│   │   └── AddStudent.jsx
│   │
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
├── pom.xml
├── .gitignore
└── README.md

Database Design

Database Name: student_management

The application uses three main tables.

Departments
Column	Description
id	Primary key
dept_name	Department name
description	Department description
Courses
Column	Description
id	Primary key
course_name	Course name
duration	Course duration
fees	Course fees
Students
Column	Description
id	Primary key
name	Student name
email	Student email
age	Student age
dept_id	Department foreign key
course_id	Course foreign key
Database Relationships
One Department can have multiple Students.
One Course can have multiple Students.
Each Student belongs to one Department and one Course.

Implemented using JPA @ManyToOne and @JoinColumn annotations.

🔗 REST API Endpoints

Backend URL: http://localhost:8080

Student APIs
HTTP Method	Endpoint	Description
GET	/students	Get all students
GET	/students/{id}	Get student by ID
POST	/students	Add a student
PUT	/students/{id}	Update student
DELETE	/students/{id}	Delete student
Department API
HTTP Method	Endpoint	Description
GET	/departments	Get all departments
Course API
HTTP Method	Endpoint	Description
GET	/courses	Get all courses

Installation and Setup
Prerequisites

Install the following tools:

Java JDK
MySQL Server
Node.js and npm
Git

Maven can be used through the included Maven Wrapper.

Step 1: Clone the Repository
bash
git clone https://github.com/YOUR_USERNAME/student-management-system.git

cd student-management-system

Step 2: Create MySQL Database

Open MySQL Workbench and execute:

sql
CREATE DATABASE student_management;

Step 3: Configure Database Credentials

Open:

src/main/resources/application.properties

The application uses environment variables for database configuration.

properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/student_management}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.open-in-view=false

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080


Set the environment variables in PowerShell:

powershell
$env:DB_URL="jdbc:mysql://localhost:3306/student_management"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"


Replace the username and password with your MySQL credentials.

Step 4: Run the Backend

From the project root directory:

powershell
.\mvnw.cmd spring-boot:run


Backend runs at:

http://localhost:8080

Step 5: Run the Frontend

Open another terminal:

powershell
cd frontend
npm install
npm run dev


Frontend runs at:

http://localhost:5173

Testing

Backend unit testing is implemented using:

JUnit
Mockito

Run the test suite using Maven Wrapper:

powershell
.\mvnw.cmd clean test


The test suite completed successfully during development.

Testing includes:

Student CRUD operations.
Service layer functionality.
Exception handling.
Validation.
Repository interactions.
API functionality.
Search and filtering.
Pagination.
Frontend functionality.
Responsive UI testing.

Concepts Learned

Through this project, I gained practical experience in:

Java and Object-Oriented Programming.
Spring Boot application development.
REST API development.
Controller-Service-Repository architecture.
Dependency Injection and Constructor Injection.
JPA and Hibernate.
MySQL database relationships.
JPQL and Native SQL queries.
Derived query methods.
Pagination and sorting.
React components and JSX.
React Hooks (useState and useEffect).
API integration using fetch().
Form validation.
Exception handling.
JUnit and Mockito testing.
Maven build and dependency management.

Project Objective

The main objective of this project was to develop a complete full-stack application and understand how frontend, backend, and database technologies work together.

This project helped me gain practical knowledge of building, integrating, and testing a real-world web application.
