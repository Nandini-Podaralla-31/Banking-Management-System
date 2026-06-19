# 🏦 Banking Management System

## Overview

A console-based Banking Management System developed using **Java, JDBC, and MySQL**. The application allows users to perform basic banking operations and demonstrates the use of Object-Oriented Programming, JDBC connectivity, SQL CRUD operations, and database transactions.

---

## Features

* Add a new bank account
* View all bank accounts
* Search an account by account number
* Deposit money
* Withdraw money
* Delete an account
* Transfer money between accounts
* Transaction management using **Commit** and **Rollback**
* Input validation using exception handling

---

## Technologies Used

* Java
* JDBC
* MySQL
* IntelliJ IDEA

---
## Key Concepts

- Object-Oriented Programming (OOP)
- JDBC Connectivity
- SQL CRUD Operations
- Exception Handling
- Database Transactions (Commit & Rollback)
- PreparedStatement and ResultSet
---

## Project Status

-Completed as a Core Java + JDBC + MySQL learning project.
---

Future updates will include Spring Boot APIs, transaction history, and authentication.

## Project Structure

```
BankingManagementSystem
│
├── src
│   ├── Database
│   │   └── DBconnection.java
│   ├── model
│   │   └── BankAccount.java
│   ├── service
│   │   └── BankService.java
│   └── Main.java
│
├── README.md
└── .gitignore
```

---

## Database

**Database Name:** `bankdb`

**Table Name:** `accounts`

| Column              | Type              |
| ------------------- | ----------------- |
| account_number      | INT (Primary Key) |
| account_holder_name | VARCHAR(100)      |
| account_type        | VARCHAR(50)       |
| balance             | DOUBLE            |

---

## Concepts Practiced

* Object-Oriented Programming (OOP)
* Packages and Classes
* Constructors and Encapsulation
* JDBC Connectivity
* PreparedStatement
* ResultSet
* CRUD Operations
* Exception Handling
* Transactions (Commit & Rollback)

---

## How to Run

1. Clone this repository.
2. Create a MySQL database named `bankdb`.
3. Create the `accounts` table.
4. Update the MySQL username and password in `DBconnection.java`.
5. Run `Main.java`.

---

## Future Improvements

* Transaction History
* User Authentication
* Interest Calculation
* Spring Boot REST API
* Frontend Integration

---

## Author

**Nandini**

This project was built as a learning project to practice Java, JDBC, and MySQL fundamentals.
