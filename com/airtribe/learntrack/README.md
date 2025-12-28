# LearnTrack: Student & Course Management System

### Project Description
LearnTrack is a console-based management system built with Core Java to manage students, courses, and enrollments.

### Features
**Student Management**: Add, view, and deactivate students.
**Course Management**: Add and view courses. 
**Enrollment**: Link students to courses with unique IDs. 

### How to Compile and Run
1. Open terminal in the `src` directory. 
2. Compile: `javac com/airtribe/learntrack/Main.java`
3. Run: `java com.airtribe.learntrack.Main`

### Class Diagram
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName()
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName()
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
        -String status
    }

    class IdGenerator {
        <<utility>>
        -static int studentIdCounter
        -static int courseIdCounter
        -static int enrollmentIdCounter
        +static getNextStudentId()
        +static getNextCourseId()
        +static getNextEnrollmentId()
    }

    Person <|-- Student : Inheritance 
    Student "1" -- "many" Enrollment : Enrolled in
    Course "1" -- "many" Enrollment : Contains