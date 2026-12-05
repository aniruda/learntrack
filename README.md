# LearnTrack – Student & Course Management System

LearnTrack is a console-based, menu-driven Student & Course Management System built in Core Java.
Admins can manage **Students**, **Courses** and **Enrollments**. All data is kept in memory using `ArrayList`.

## Features

- **Students**: add (with or without email), view all, search by ID, update email/batch, deactivate (soft delete)
- **Courses**: add, view all, activate/deactivate
- **Enrollments**: enroll a student in a course, view enrollments for a student, view all, mark COMPLETED/CANCELLED
- **Validation**: invalid menu options, non-numeric input, unknown IDs, invalid email, inactive student/course, duplicate active enrollment
- **Polymorphism demo**: menu option 4 prints `getDisplayName()` for a `Person`, a `Trainer` and a `Student`

Sample data (2 students, 2 courses) is loaded at startup so you can try things immediately.

## Project Structure

```
learntrack/
├── README.md
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   └── Design_Notes.md
└── src/com/airtribe/learntrack/
    ├── entity/      Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
    ├── service/     StudentService, CourseService, EnrollmentService
    ├── ui/          Main (menus), ConsoleInput (package-private input helper)
    ├── exception/   EntityNotFoundException, InvalidInputException
    └── util/        IdGenerator, InputValidator
```

## Class Diagram

```mermaid
classDiagram
    direction TB

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }
    class Trainer {
        -String expertise
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentService {
        -List~Student~ students
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +findStudentById(id) Student
        +listStudents() List~Student~
        +listStudents(activeOnly) List~Student~
        +updateStudent(id, email, batch) Student
        +deactivateStudent(id)
        +removeStudent(id)
    }
    class CourseService {
        -List~Course~ courses
        +addCourse(name, description, weeks) Course
        +findCourseById(id) Course
        +listCourses() List~Course~
        +activateCourse(id)
        +deactivateCourse(id)
    }
    class EnrollmentService {
        -List~Enrollment~ enrollments
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsForStudent(studentId) List~Enrollment~
        +listEnrollments() List~Enrollment~
        +markCompleted(enrollmentId)
        +markCancelled(enrollmentId)
    }

    class Main {
        +main(String[] args)$
    }
    class ConsoleInput {
        ~readLine(prompt) String
        ~readInt(prompt) int
    }
    class IdGenerator {
        <<utility>>
        -int studentIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }
    class InputValidator {
        <<utility>>
        +requireNonBlank(value, field)$ String
        +isValidEmail(email)$ boolean
        +parseInt(value, field)$ int
    }
    class EntityNotFoundException
    class InvalidInputException
    class Exception

    Person <|-- Student
    Person <|-- Trainer
    Exception <|-- EntityNotFoundException
    Exception <|-- InvalidInputException

    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId

    StudentService "1" o-- "*" Student
    CourseService "1" o-- "*" Course
    EnrollmentService "1" o-- "*" Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    Main --> ConsoleInput

    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> InputValidator
    ConsoleInput ..> InputValidator
    StudentService ..> EntityNotFoundException : throws
    EnrollmentService ..> InvalidInputException : throws
```

**Legend:** `<|--` inheritance · `o--` holds a list of · `-->` uses · `..>` depends on · `$` static · `-` private · `+` public · `~` package-private

## Requirements

- JDK 17 or later (uses switch expressions `case X ->`). Developed and tested on JDK 21.

## How to Compile and Run

### Terminal (macOS / Linux)

```bash
cd learntrack
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```

### Terminal (Windows PowerShell)

```powershell
cd learntrack
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.airtribe.learntrack.ui.Main
```

### IntelliJ IDEA / Eclipse

1. Open the `learntrack` folder as a project.
2. Mark `src` as the Sources Root.
3. Run `com.airtribe.learntrack.ui.Main`.

## Sample Session

```
=== Welcome to LearnTrack ===
MAIN MENU
1. Student Management
2. Course Management
3. Enrollment Management
4. Show People (polymorphism demo)
0. Exit
Choose an option: 3
-- Enrollment Management --
Choose an option: 1
Student ID: 1001
Course ID: 101
Enrolled. Enrollment ID 1
```

ID ranges: students start at 1001, courses at 101, enrollments at 1.
