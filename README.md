# Teacher Management GUI

A Java Swing desktop app for managing lecturers and tutors, built in BlueJ as a first-year programming project.

## Features

- Add lecturers and tutors, each with a unique ID
- Grade assignments through a lecturer
- Set a tutor's salary, with a raise based on performance
- Remove tutors who are not certified
- View all lecturers or all tutors

Data is held in memory only, so it is lost when the app closes.

## Screenshots

**Adding a lecturer**

![Add Lecturer form filled in with sample data](docs/images/add-lecturer.png)

**Adding a tutor**

![Add Tutor form filled in with sample data](docs/images/add-tutor.png)

**Grading an assignment**

![Grade Assignment form filled in with sample data](docs/images/assign-grade.png)

**Setting a salary**

![Set Salary form filled in with sample data](docs/images/set-salary.png)

**Viewing tutors**

![Tutor Information window listing one tutor](docs/images/tutor-information.png)

## Running it

You need a Java Development Kit (JDK), version 8 or later.

**From a terminal**, in the project folder:

```
javac *.java
java teacherGUI
```

**In IntelliJ IDEA, Eclipse, NetBeans or VS Code** (with the Java extensions): open or import the folder as a Maven project using `pom.xml`, then run `teacherGUI`.

**With Maven**, to build a runnable JAR:

```
mvn package
java -jar target/teacher-management-gui.jar
```

**In BlueJ:** open the project, click Compile, then right-click `teacherGUI` and run `main`.

## Rules

- **Grading:** the department must match the lecturer's exactly, and the years of experience entered must be at least 5.
- **Salary:** the tutor must work more than 20 hours and have a performance index of 6 to 10. Approving a salary certifies the tutor.
- **Removal:** certified tutors cannot be removed.

| Performance index | Raise |
| --- | --- |
| 6–7 | 5% |
| 8–9 | 10% |
| 10 | 20% |

## Classes

| Class | Purpose |
| --- | --- |
| `Teacher` | Base class with the details all teachers share |
| `Lecturer` | Extends `Teacher` with department, experience and grading |
| `Tutor` | Extends `Teacher` with salary, performance and certification |
| `teacherGUI` | The Swing interface and program entry point |

```mermaid
classDiagram
    Teacher <|-- Lecturer
    Teacher <|-- Tutor
    teacherGUI o-- "0..*" Teacher : stores
    class Teacher {
        -int teacherId
        -String teacherName
        -String address
        -String workingType
        -String employmentStatus
        -int workingHours
        +setWorkingHours(int)
        +displayTeacherInformation()
    }
    class Lecturer {
        -String department
        -int yearsOfExperience
        -int gradedScore
        -boolean hasGraded
        +gradeAssignment(int, String, int) boolean
    }
    class Tutor {
        -double salary
        -String specialization
        -String academicQualifications
        -int performanceIndex
        -boolean isCertified
        +setSalary(double, int) boolean
        +removeTutor()
    }
    class teacherGUI {
        -ArrayList~Teacher~ teacher
        +displayLecturerInformation()
        +displayTutorInformation()
    }
```

## How a salary is approved

```mermaid
flowchart TD
    A[Enter tutor ID, salary and performance index] --> B{Tutor exists?}
    B -- No --> X[Show error]
    B -- Yes --> C{Index 6 to 10 and more than 20 hours?}
    C -- No --> X
    C -- Yes --> D{Performance index}
    D -- 6 or 7 --> E[5% raise]
    D -- 8 or 9 --> F[10% raise]
    D -- 10 --> G[20% raise]
    E --> H[Save salary and certify tutor]
    F --> H
    G --> H
```
