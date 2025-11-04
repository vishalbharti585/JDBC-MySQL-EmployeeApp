# 🧩 Java JDBC MySQL Employee Management System

This project demonstrates how to connect **Java** with **MySQL** using **JDBC (Java Database Connectivity)** to perform basic **CRUD operations** such as inserting and viewing employee records.  
It’s a beginner-friendly project showing how real-world applications interact with relational databases.

---

## 🚀 Features

✅ Connects Java with MySQL using JDBC  
✅ Insert new employee records securely using `PreparedStatement`  
✅ Fetch and display all employees from the database  
✅ Simple **menu-driven console UI** for user interaction  
✅ Proper **exception handling** for duplicate entries and connection issues  

---

## 🧠 Concepts Used

- JDBC Driver (`com.mysql.cj.jdbc.Driver`)
- `Connection`, `Statement`, and `PreparedStatement`
- SQL Commands: `INSERT`, `SELECT`, `CREATE`, `DROP`
- Exception handling (`SQLException`, `ClassNotFoundException`)
- Console input with `Scanner`

---

## ⚙️ Setup Instructions

### 1️⃣ Install and Configure MySQL
1. Make sure MySQL is installed and running.
2. Open **MySQL Command Line** or **Workbench**, and run:

```sql
CREATE DATABASE companydb;
USE companydb;

CREATE TABLE Employee (
    EmpID INT PRIMARY KEY,
    Name VARCHAR(50),
    Salary DOUBLE
);

INSERT INTO Employee VALUES
(101, 'Vishal Bharti', 50000),
(102, 'Ashish Kumar', 48000),
(103, 'Navneet Kumar', 45000),
(104, 'Rohit Sharma', 52000),
(105, 'Neha Gupta', 47000),
(106, 'Aman Verma', 55000),
(107, 'Simran Kaur', 53000),
(108, 'Karan Mehta', 60000),
(109, 'Priya Singh', 49000),
(110, 'Deepak Yadav', 51000);
