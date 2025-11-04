# 🧩 Connecting to MySQL and Fetching Data from a Table (Java JDBC)

This project demonstrates how to connect **Java** with **MySQL** using **JDBC (Java Database Connectivity)** and fetch data from a table named `Employee`.  
It helps beginners understand how to establish a connection between Java and a MySQL database, execute SQL queries, and display results using JDBC classes.

---

## 🚀 Objective

To develop a Java program that connects to a MySQL database and retrieves data from a single table named **Employee** using JDBC.

---

## 🧠 Concepts Covered

- Loading the **MySQL JDBC Driver**
- Establishing database connection using `DriverManager`
- Using **Connection**, **Statement**, and **ResultSet** classes
- Executing SQL commands (`SELECT`)
- Iterating through result sets to display data
- Handling exceptions and closing connections properly

---

## ⚙️ Setup Instructions

### 1️⃣ Install and Configure MySQL

Make sure MySQL is installed and running.  
Open **MySQL Command Line** or **MySQL Workbench**, then run the following:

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
