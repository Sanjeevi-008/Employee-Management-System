# Employee Management System

A console-based Employee Management System developed using **Java, MySQL, and JDBC**. This project allows users to manage employee records through CRUD (Create, Read, Update, Delete) operations.

The application demonstrates how a Java application connects to a relational database and performs database operations using JDBC.

## Project Overview

The Employee Management System provides a simple menu-driven interface to manage employee information.

Users can:
- Add new employee records.
- View all employee records.
- Edit existing employee details.
- Delete employee records.
- Exit the application.

Employee information is stored in a MySQL database and accessed through Java Database Connectivity (JDBC).

## Features

- **Add Employee:** Insert new employee details into the database.
- **View Employees:** Retrieve and display employee records.
- **Edit Employee:** Update existing employee information.
- **Delete Employee:** Remove employee records using their employee ID.
- **Database Connectivity:** Connect Java with MySQL using JDBC.
- **Prepared Statements:** Execute parameterized SQL queries.
- **DAO-based organization:** Separate database operations from the menu interface.
- **Exception Handling:** Handle database-related errors.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Relational database |
| JDBC | Java-to-MySQL connectivity |
| MySQL Connector/J | JDBC driver |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Source code hosting |

## Project Structure

```text
Employee-Management-System/
│
├── src/
│   ├── Main.java
│   ├── DBConnection.java
│   ├── DOA.java
│   └── EmployeeOptions.java
│
├── .gitignore
└── README.md
```

### Java Class Responsibilities

**1. Main.java**
- Entry point of the application.
- Establishes the database connection.
- Starts the employee management menu.

**2. DBConnection.java**
- Handles MySQL database connectivity.
- Uses JDBC `DriverManager` to establish a connection.
- Provides a database connection to the application.

**3. DOA.java**
- Handles database operations.
- Contains methods for adding, viewing, editing, and deleting employee records.
- Uses JDBC `PreparedStatement` and `ResultSet`.

**4. EmployeeOptions.java**
- Displays the menu to the user.
- Accepts user input using Scanner.
- Calls the appropriate database operation based on the selected option.

## Database Structure

**Database Name:** `employee_management`

**Table Name:** `employees`

The application uses a single table named `employees` to store employee information.

### Table Schema

| Column | Data Type | Constraint | Description |
|---|---|---|---|
| id | INT | PRIMARY KEY | Unique employee ID |
| name | VARCHAR(100) | NOT NULL | Employee name |
| age | INT | — | Employee age |
| department | VARCHAR(50) | — | Employee department |
| salary | DOUBLE | — | Employee salary |

### Database Relationship

```text
employee_management
        |
        |
    employees
        |
        ├── id (INT) PRIMARY KEY
        ├── name (VARCHAR 100)
        ├── age (INT)
        ├── department (VARCHAR 50)
        └── salary (DOUBLE)
```

### SQL Database Setup

Run the following SQL commands in MySQL Workbench or your MySQL command-line client.

**Step 1: Create the database**

```sql
CREATE DATABASE employee_management;
```

**Step 2: Select the database**

```sql
USE employee_management;
```

**Step 3: Create the employees table**

```sql
CREATE TABLE employees (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT,
    department VARCHAR(50),
    salary DOUBLE
);
```

**Step 4: Insert sample employee records**

```sql
INSERT INTO employees
(id, name, age, department, salary)
VALUES
(102, 'Arun', 22, 'IT', 25000),
(103, 'Kumar', 25, 'HR', 30000),
(104, 'Priya', 23, 'Finance', 28000);
```

**Step 5: View employee records**

```sql
SELECT * FROM employees;
```

### Sample Database Output

| id | name | age | department | salary |
|---:|---|---:|---|---:|
| 102 | Arun | 22 | IT | 25000 |
| 103 | Kumar | 25 | HR | 30000 |
| 104 | Priya | 23 | Finance | 28000 |

*The sample records above are for demonstration purposes.*

## Application Workflow

```text
        Start Application
               |
               v
       Establish JDBC Connection
               |
               v
        Display Main Menu
               |
      +--------+--------+
      |        |        |
      v        v        v
     Add      View     Edit
      |        |        |
      +--------+--------+
               |
               v
            Delete
               |
               v
       Execute SQL Queries
               |
               v
       Update MySQL Database
               |
               v
         Continue / Exit
```

## JDBC Concepts Used

### 1. DriverManager
Used to establish a connection between the Java application and MySQL database.

### 2. Connection
Represents the active connection to the MySQL database.

### 3. PreparedStatement
Used to execute parameterized SQL queries for database operations.

### 4. ResultSet
Used to retrieve and process records returned by SQL SELECT queries.

### 5. CRUD Operations

| Operation | SQL Command | Purpose |
|---|---|---|
| Create | INSERT | Add employee records |
| Read | SELECT | Retrieve employee records |
| Update | UPDATE | Modify employee details |
| Delete | DELETE | Remove employee records |

## Installation and Setup

### Prerequisites

Before running this project, install:

- Java Development Kit (JDK)
- MySQL Server
- IntelliJ IDEA (or another Java IDE)
- MySQL Connector/J

### Step 1: Clone the Repository

```bash
git clone https://github.com/Sanjeevi-008/Employee-Management-System.git
```

### Step 2: Open the Project

Open the cloned project folder in IntelliJ IDEA.

### Step 3: Configure MySQL

1. Start your MySQL server.
2. Execute the database setup SQL commands given above.
3. Confirm that the `employee_management` database and `employees` table exist.

### Step 4: Configure Database Connection

Open `DBConnection.java` and configure your local database credentials.

Database URL:

```java
jdbc:mysql://localhost:3306/employee_management
```

Use your own MySQL username and password.

**Important:** Never upload your actual database password or credentials to GitHub.

### Step 5: Add MySQL Connector/J

Download MySQL Connector/J and add its JAR file to your project's dependencies or classpath.

Official download:

https://dev.mysql.com/downloads/connector/j/

### Step 6: Run the Application

Run `Main.java` from IntelliJ IDEA.

The application should establish a database connection and display the employee management menu.

## Git and GitHub

This project is maintained using Git and hosted on GitHub.

**Repository:**  
https://github.com/Sanjeevi-008/Employee-Management-System

Clone the repository:

```bash
git clone https://github.com/Sanjeevi-008/Employee-Management-System.git
```

Push future changes:

```bash
git add .
git commit -m "Describe your changes"
git push
```

## Learning Outcomes

Through this project, I gained practical experience in:

- Java programming and object-oriented concepts.
- Connecting Java applications with MySQL.
- Understanding JDBC architecture.
- Performing CRUD operations.
- Writing SQL queries.
- Using PreparedStatement and ResultSet.
- Organizing database operations using a DAO-style class.
- Managing source code using Git and GitHub.
- Debugging database connection issues.

## Future Improvements

Possible enhancements for future versions:

- Add employee search functionality.
- Implement input validation.
- Improve the user interface.
- Add employee authentication and login.
- Introduce a graphical user interface using Java Swing or JavaFX.
- Add better separation of application and database configuration.

## Author

**Sanjeevi**

Bachelor of Computer Applications (BCA)

GitHub: https://github.com/Sanjeevi-008

---

⭐ If you find this project useful, feel free to explore the repository and share your feedback.

**Thank you for visiting!**