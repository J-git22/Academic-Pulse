# AcademicPulse - KNUST Personal Academic Intelligence System

## 1. Project Title
**AcademicPulse: KNUST Personal Academic Intelligence System**

## 2. Project Overview
AcademicPulse is a Java-based Object-Oriented Programming (OOP) application designed specifically for Kwame Nkrumah University of Science and Technology (KNUST) students. It acts as a personal academic companion, allowing students to track their performance, analyze semester results, calculate Cumulative Weighted Average (CWA), and formulate strategic learning plans for upcoming semesters. 

The application utilizes a rich GUI built with Java Swing and ensures that your academic records are safely stored on disk (via Object Serialization) for easy access next time you launch the app.

## 3. Problem Being Solved
Many students rely on manual calculation or generic applications to track their performance. AcademicPulse provides a KNUST-specific, strategic approach. It not only tells students what their CWA is, but diagnostically explains *why* it changed, *which* courses affected it the most, and *how* to prepare for future courses based on personal academic history.

## 4. KNUST Academic Rules Used
The application implements the standard KNUST grading system:
- **70–100**: A (Excellent)
- **60–69**: B (Very Good)
- **50–59**: C (Good)
- **40–49**: D (Pass)
- **0–39**: F (Fail)

## 5. CWA Calculation
The CWA is dynamically computed without manual input using the formula:
`CWA = Total Weighted Marks / Total Credit Hours`
Where: `Weighted Mark = Course Mark × Credit Hours`

## 6. Semester Performance Analysis
After logging a semester's marks, AcademicPulse generates a detailed report encompassing:
- Semester average and CWA contribution
- Identification of best/worst courses
- A diagnosis detailing why the CWA increased or dropped

## 7. Level Completion Analysis
AcademicPulse aggregates data across semesters within a given level (e.g., Level 100) to evaluate progression, showing improvements or declines.

## 8. Strategic Learning Plan
By inputting upcoming courses (prior to the semester), the system generates a tailored learning strategy prioritizing courses based on past weaknesses and course weight (Credit Hours).

## 9. OOP Concepts Demonstrated
- **Encapsulation**: Used thoroughly in models like `Student`, `Semester`, and `Course` to protect internal states.
- **Inheritance**: `CourseResult` and `UpcomingCourse` inherit from `Course`.
- **Polymorphism**: `LearningStrategy` has various subclasses (`ProgrammingStrategy`, `TheoryStrategy`) that define distinct `.getRecommendedApproach()` implementations.
- **Composition**: A `Student` contains `AcademicLevels`, which contain `Semesters`, which contain `Courses`.
- **Separation of Concerns**: Distinct packages for `model`, `service`, `analytics`, `strategy`, `util`, and `ui`.

## 10. System Architecture
- `model`: Contains all domain entities.
- `util`: Helpers like `DataManager` (for persistence) and `KNUSTGradingCalculator`.
- `analytics`: Computes stats like CWA and performance trends.
- `service`: Orchestrates models and analytics to generate readable string reports.
- `strategy`: Generates learning strategies based on models.
- `ui`: A complete Java Swing Graphical User Interface.

## 11. How to Run the System
Compile the project from the `src` directory and execute `Main`.

```bash
cd src
javac Main.java
java Main
```

## 12. Future Improvements
- Migration to a fully fledged Database (e.g., SQLite or PostgreSQL).
- Integration with an online dashboard or mobile app using a modern frontend framework.
