# Employee Leave Management System

A desktop application built with Java Swing and MySQL for managing employee records and leave requests, developed as a project for MIT Semester 2.

## Features
- **User Authentication** — Login and registration system with role-based access (Admin/User)
- **Employee Management** — Add, edit, search, and view employee records
- **Department Management** — Organize employees by department
- **Leave Request System** — Employees can submit leave requests
- **Admin Panel** — Admins can review and manage leave requests across the organization
- **Leave Status Tracking** — Users can check the status of their submitted leave requests
- **Dashboard** — Central navigation hub for the application

## Tech Stack
- **Language:** Java (with a Groovy entry point)
- **UI:** Java Swing
- **Database:** MySQL (via MySQL Connector/J)
- **Architecture:** DAO pattern for database operations, separate Model classes for data entities

## Project Structure
src/
├── DAO/ # Data Access Objects for DB operations
├── DataBaseConnection/ # Database connection handling
├── Main/ # Application entry point
├── Model/ # Data models (Employee, Department, LeaveRequest, LeaveStatus)
└── Swing/ # UI forms (Login, Register, Dashboard, Employee & Leave management)


## Database Schema
The system uses a MySQL database named `ELMS` with 5 tables:
- **Department** — department details
- **Employee** — employee records linked to departments
- **Leave_Request** — leave applications submitted by employees
- **Leave_Status** — approval status of each leave request
- **Admin** — admin/user login credentials with roles

Run `elms.sql` (included in this repo) in MySQL to create the schema and sample data.

## Setup
1. Install MySQL and run `elms.sql` to create the `ELMS` database and tables
2. Update the connection details (host, username, password) in `DataBaseConnection/DBConnection.java`
3. Add the MySQL Connector/J and Groovy libraries to your classpath (see `lib/`)
4. Run `Main.groovy` or `MainApp.java` to launch the application

