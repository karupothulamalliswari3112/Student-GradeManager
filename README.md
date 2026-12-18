# Student Grade Manager

A Java-based console application developed as part of my Java Development Internship at Virtual Works.

## Features

- Add multiple students.
- Store marks for five subjects.
- Validate marks between 0 and 100.
- Prevent duplicate roll numbers.
- Calculate total marks and percentage.
- Automatically assign grades.
- Display all student records in a formatted table.
- Identify the class topper.
- Search students using roll numbers.
- Handle invalid user input.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList and Collections
- Scanner
- Exception Handling
- VS Code

## Project Structure

```text
StudentGradeManager/
└── src/
    ├── Main.java
    ├── model/
    │   └── Student.java
    ├── service/
    │   ├── GradeService.java
    │   └── StudentService.java
    ├── util/
    │   └── InputValidator.java
    └── ui/
        └── ConsoleMenu.java
```

## How to Run

### Prerequisites

- JDK 21 or later
- Visual Studio Code

### Compile

Open the terminal in the project folder and execute:

```bash
javac -d out src/Main.java src/model/Student.java src/service/GradeService.java src/service/StudentService.java src/util/InputValidator.java src/ui/ConsoleMenu.java
```

### Run

```bash
java -cp out Main
```

## Grading System

| Percentage | Grade |
|---|---|
| 90 and above | A |
| 75–89.99 | B |
| 60–74.99 | C |
| 40–59.99 | D |
| Below 40 | F |

## Internship

**Organization:** Virtual Works

**Domain:** Java Development

**Project:** Student Grade Manager (Console)

## Author

Developed as part of the Java Development Internship.
