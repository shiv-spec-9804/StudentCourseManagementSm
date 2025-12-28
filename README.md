## Project Description
This project is a Java-based application developed to demonstrate clean code practices, object-oriented programming concepts, and proper documentation.  
It focuses on maintainable design using core Java features such as collections, inheritance, and static members where appropriate.

The code is structured for readability, scalability, and ease of understanding, following standard Java conventions.

---

##ARCHITECTURE FLOW
┌──────────────┐
│     USER     │
│ (Admin)      │
└──────┬───────┘
│
▼
┌──────────────────────┐
│     Main.java        │
│ (Menu / Console UI)  │
│                      │
│ - Show menu          │
│ - Read input         │
│ - Call services      │
└──────┬───────────────┘
│
▼
┌──────────────────────┐
│   SERVICE LAYER      │
│                      │
│ StudentService       │
│ CourseService        │
│ EnrollmentService    │
│                      │
│ - Business rules     │
│ - Validation         │
│ - Create entities    │
└──────┬───────────────┘
│
▼
┌──────────────────────┐
│  REPOSITORY LAYER    │
│                      │
│ StudentRepository    │
│ CourseRepository     │
│ EnrollmentRepository │
│                      │
│ - ArrayList storage  │
│ - save / find        │
└──────┬───────────────┘
│
▼
┌──────────────────────┐
│   ENTITY LAYER       │
│                      │
│ Student              │
│ Course               │
│ Enrollment           │
│ Person               │
│                      │
│ - Data only          │
└──────────────────────┘


## How to Compile and Run

### Prerequisites
- Java JDK 8 or higher
- Command line or any Java IDE (IntelliJ IDEA / Eclipse)

---

### Compile the Project
Open terminal in the project root directory and run:

```bash
javac -d out src/**/*.java
