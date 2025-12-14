# Architecture

This document describes the high-level structure of the E-learning Swing application.

## Layers

- Models (`src/model`): POJOs that represent domain entities (e.g., `Course`, `Module`, `Quiz`, `Question`, `Certificate`, `Assignment`, `Student`). These are Serializable to support simple persistence.

- Service (`src/service/DataService.java`): a single central service that loads and saves all data from `data/*.dat` files using Java object serialization. It provides methods for authentication, course management, assignment handling, quiz submission and certificate generation.

- UI (`src/gui`): Swing `JFrame` classes implement the user interface. UI is currently simple and synchronous; long-running tasks should be moved to background threads (e.g., `SwingWorker`) when needed.

## Persistence

Data is persisted via Java `ObjectOutputStream` to `data/users.dat`, `data/courses.dat`, `data/certificates.dat`, and `data/assignments.dat`.

Notes:
- Java serialization is fragile across model changes. Consider migrating to a JSON-based format or small embedded DB for robustness.

## Current Work
- Implemented quiz creation/import + basic quiz-taking UI and scoring.
- Implemented automatic certificate generation when a quiz is passed.
