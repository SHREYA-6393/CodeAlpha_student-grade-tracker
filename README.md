# Student Grade Tracker

A Java Swing desktop application to input and manage student grades, built as part of the **Code Alpha** internship program.

![Java](https://img.shields.io/badge/Java-8%2B-orange) ![GUI](https://img.shields.io/badge/GUI-Swing-blue)

<img width="959" height="563" alt="Screenshot 2026-07-17 144252" src="https://github.com/user-attachments/assets/a2eb0fac-a52d-4fe1-b12d-6dc4652d4f0b" />


## Features

- **Add, update, delete, and search** student records
- **Live statistics bar** — total students, average marks, highest and lowest scores (with student names), updated automatically
- **Summary report** — one click generates a formatted report of all students plus class statistics
- **Automatic grade calculation** from marks (A+ to F)
- **Input validation** — marks range (0–100), duplicate ID prevention, empty field checks, and clear error messages
- **Delete confirmation** dialog to prevent accidental removals
- **Clean, modern UI** — color-coded buttons, styled table, click a row to load it into the form

## Grading Scale

| Marks    | Grade |
|----------|-------|
| 90 – 100 | A+    |
| 80 – 89  | A     |
| 70 – 79  | B     |
| 60 – 69  | C     |
| 50 – 59  | D     |
| Below 50 | F     |

## Project Structure

| File | Purpose |
|------|---------|
| `Main.java` | Entry point — launches the GUI on the Swing event thread |
| `Student.java` | Model class holding student data; calculates the grade from marks |
| `StudentManager.java` | Manages the student list (`ArrayList`) — CRUD operations and statistics (average, highest, lowest) |
| `StudentGradeTrackerGUI.java` | Swing user interface — form, table, stats bar, and summary report |

## Requirements

- Java JDK 8 or higher (uses only standard libraries — no external dependencies)

## How to Run

1. Open a terminal in the project folder.
2. Compile:

   ```bash
   javac *.java
   ```

3. Run:

   ```bash
   java Main
   ```

## How to Use

1. Fill in the **Student ID, Name, Roll Number, Subject, and Marks** fields.
2. Click **Add** to save the student — the table and stats bar update instantly.
3. Click any **table row** to load that student into the form, then use **Update** or **Delete**.
4. Enter an ID and click **Search** to look up a student.
5. Click **Report** to view a summary report of all students with class statistics.
6. **Clear** resets the form fields.

## Assignment Requirements Checklist

- [x] Input and manage student grades
- [x] Calculate average, highest, and lowest scores
- [x] Use `ArrayList` to store and manage data
- [x] Display a summary report of all students
- [x] GUI-based interface (Java Swing)

## Notes

Data is stored in memory only — records are cleared when the application closes. Adding file or database persistence would be a good future enhancement.
