# 🧩 Java Task Board (Jira-like)

## 📌 Overview

This project is a simple **Task Board system** developed in Java, inspired by tools like Jira and Trello.
It allows users to create, manage, and delete boards using a console-based interface.

The project follows a layered architecture to simulate a real backend system.

---

## 🚀 Features

* Create a new board
* Delete an existing board
* List boards (optional improvement)
* Console-based interaction (CLI)
* Integration with MySQL database

---

## 🏗️ Project Architecture

```
com.board
│
├── controller
│   └── BoardController.java
│
├── service
│   └── BoardService.java
│
├── repository
│   └── BoardRepository.java
│
├── model
│   └── Board.java
│
├── database
│   └── ConnectionFactory.java
│
├── ui
│   └── Menu.java
│
└── Main.java
```

---

## 🧠 Architecture Explanation

* **Model** → Represents entities (Board)
* **Repository** → Handles database access (JDBC)
* **Service** → Business logic layer
* **Controller** → Receives user input and calls services
* **UI** → Console menu
* **Database** → Connection configuration

---

## 🛠️ Technologies Used

* Java (JDK 17+ recommended)
* JDBC
* MySQL
* IntelliJ IDEA

---

## ⚙️ Database Configuration

### 1. Create database

```sql
CREATE DATABASE board;
```

### 2. Create table

```sql
CREATE TABLE boards (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
```

---

## 🔌 Connection Configuration

Update your `ConnectionFactory.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3307/board";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

> ⚠️ Use the correct port (3306 or 3307 depending on your MySQL setup)

---

## 📦 Dependencies

You must include the MySQL JDBC driver:

```
mysql:mysql-connector-java:8.0.33
```

---

## ▶️ How to Run

1. Start MySQL server
2. Run the project:

```
Main.java
```

3. Use the menu:

```
===== TASK BOARD MENU =====
1 - Create board
2 - Select board
3 - Delete board
0 - Exit
```

---

## 🧪 Example Flow

```
1 - Create board
Enter board name:
My Board
```

Then check in MySQL:

```sql
SELECT * FROM boards;
```

---

## ⚠️ Common Errors & Fixes

### ❌ No suitable driver

✔ Add JDBC dependency

### ❌ Communications link failure

✔ Check:

* MySQL is running
* Correct port

### ❌ Table doesn't exist

✔ Create table `boards`

### ❌ InputMismatchException

✔ Use:

```java
Long.parseLong(scanner.nextLine());
```

---

## 🔥 Future Improvements

* Add columns (To Do, Doing, Done)
* Add cards (tasks)
* Update board
* List boards
* GUI (JavaFX or Swing)
* REST API (Spring Boot)

---

## 👨‍💻 Author

Developed as a learning project to practice:

* Java backend structure
* JDBC
* Clean architecture concepts

---

## 📄 License

This project is for study purposes.
![Java](https://img.shields.io/badge/Java-17-blue)
![MySQL](https://img.shields.io/badge/MySQL-Database-orange)
