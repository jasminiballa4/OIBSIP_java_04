# 📝 Online Examination System — Java Console App

OIBSIP Java Internship | Task 4

A console-based Online Examination System built in Java using 5 classes with login, profile update, MCQ exam, countdown timer, auto-submit, and logout.

## Classes

| Class | Purpose |
|-------|---------|
| `User.java` | Stores user profile and password |
| `Question.java` | Stores each MCQ question and options |
| `Exam.java` | Runs the exam with timer and auto-submit |
| `Session.java` | Manages session, profile update, logout |
| `Main.java` | Entry point — login and startup |

## Features

- Login with User ID and Password (3 attempts)
- View profile details
- Update full name, email, and password
- MCQ exam with 10 Java questions
- 2-minute countdown timer with auto-submit
- Score, percentage, grade, and answer key shown at end
- Logout / close session

## How to Run

**Step 1 — Compile all**
```
javac *.java
```

**Step 2 — Run**
```
java Main
```

## Demo Accounts

| User ID | Password |
|---------|----------|
| student01 | pass123 |
| student02 | pass456 |

## Tech Used

- Java 21
- OOP with 5 classes
- Multithreading for countdown timer
- Console-based (no external libraries)

---

Built as part of OIBSIP Java Development Internship — Task 4: Online Examination System
