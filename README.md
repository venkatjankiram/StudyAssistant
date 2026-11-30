# Study Assistant

A beginner-friendly Java console program for organizing assignments and tracking due dates.

## The Problem

College students often manage assignments across several classes, making it easy to lose track of deadlines. Study Assistant provides one place to record assignments, see what is due soon, and track completed work.

## How It Works

When the program starts, it loads saved assignments from `assignments.csv`. The user can add an assignment, view assignments sorted by due date, or mark an assignment as completed. Changes are saved to the file so they are still available the next time the program runs.

The weekly recurrence feature is an extension beyond the original MVP: when a recurring weekly assignment is marked complete, the program creates the next occurrence seven days later.

![Study Assistant system diagram](docs/StudyAssistantDiagram.png)

## MVP Features

- Add assignments with a name, course, and due date.
- View assignments sorted by due date.
- Mark assignments as completed.
- Save assignments to a local file.
- Load saved assignments when the program starts.

## Additional Feature

- Add weekly recurring assignments. Completing one creates the next week's occurrence.

## Tech Stack

- **Language:** Java
- **Libraries:** Java standard library (`java.time`, `java.util`, and `java.io`)
- **Data storage:** Local text file named `assignments.csv`
- **IDE:** jGRASP
- **Version control:** Git and GitHub
- **External APIs:** None

## Project Structure

```text
StudyAssistant/
├── src/
│   ├── Main.java
│   └── Assignment.java
├── docs/
│   ├── StudyAssistantDiagram.png
│   └── StudyAssistantDiagram.drawio
├── README.md
├── .gitignore
└── assignments.csv   (created automatically when the program saves)
```

## Setup and Running

### Requirements

- Install a Java Development Kit (JDK). Java 8 or newer is required because the program uses `LocalDate`.
- Install jGRASP, or use a terminal with `javac` and `java`.

### Run in jGRASP

1. Download or clone this repository.
2. Open `src/Assignment.java` and `src/Main.java` in jGRASP.
3. Compile both files. If compiling from `Main.java`, make sure `Assignment.java` is in the same source folder.
4. Run `Main`.
5. The program creates or updates `assignments.csv` in its working directory when assignments are saved.

### Run from a terminal

From the repository's root directory:

```bash
javac -d out src/Assignment.java src/Main.java
java -cp out Main
```

The `assignments.csv` file is created in the directory from which you run the `java` command.

## Example Run

```text
===== STUDY ASSISTANT =====
1. Add assignment
2. View assignments
3. Mark assignment completed
4. Save and exit
Choose an option: 1
Assignment name: Data Structures Homework
Course name: CS 251
Due date (YYYY-MM-DD): 2026-12-10
Repeat every week? (y/n): n
Assignment added.
```

Example input:
- Assignment name: `Math Homework`
- Course: `MA 165`
- Due date: `2026-12-10`
- Weekly recurrence: `n`

Example output when viewing assignments:

```text
===== YOUR ASSIGNMENTS =====
1. Data Structures Homework | CS 251 | Due: 2026-12-10 | Not completed
```

## Roadmap

- [x] Add assignments with names, courses, and due dates.
- [x] Display assignments sorted by upcoming deadlines.
- [x] Mark assignments as completed.
- [x] Save assignments to a file.
- [x] Load saved assignments at startup.
- [x] Add weekly recurring assignments.
- [ ] Add exam study planning.
- [ ] Generate suggested study schedules.

## Demo

Video Link: https://www.youtube.com/watch?v=pKWjSbYVpCE


