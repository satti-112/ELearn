# E-learning (Swing) — School Project

Simple Java Swing E-learning application originally built for coursework. This repository contains models, a single `DataService` for persistence, and Swing-based UI frames for students and instructors.

## Quick Start

- Build from the project root (Windows PowerShell):

```powershell
javac -d out -sourcepath src -cp src src/Main.java
java -cp out Main
```

- Or open the project in an IDE (IntelliJ IDEA / Eclipse) and run `Main`.

## What's Implemented
- User registration and login (basic, in-memory with serialized storage).
- Courses, Modules, Video lectures and Content pages.
- Browse / enroll courses UI.
- Quizzes: creation, import, taking, scoring logic (basic).
- Assignments: instructor can add, students can submit.
- Certificates: automatic certificate creation when student passes a quiz (saved in `data/certificates.dat`).
- Basic persistence using Java serialization (`data/*.dat`).

## Project Structure
- `src/model` — domain models (`Course`, `Module`, `Quiz`, `Question`, `Certificate`, `Assignment`, `Student`, etc.).
- `src/service/DataService.java` — single service for data access and persistence.
- `src/gui` — Swing frames for the application flows.

## Documentation & Notes
- See `/docs` for architecture notes and remaining tasks.
- The `data/` folder is used at runtime and is ignored by Git (see `.gitignore`).

## Remaining Work
- Improve quiz features: timer enforcement, UI resizing, better import and editing, randomization, and per-question feedback.
- Certificates: better UI for viewing/exporting certificates, signed PDF generation, and instructor-issued certificates.
- Add unit tests and migration away from Java `Serializable` to a resilient format (JSON or a simple DB).

If you'd like, I can (1) add unit tests, (2) add PDF export for certificates, or (3) improve the quiz UX next.
