<!-- Copilot instructions for the E-Learning Java Swing project -->
# Copilot / AI assistant guidance for this repository

Purpose: help AI coding agents be productive quickly in this Java Swing, file-serialized E-Learning app.

- **Quick start (build & run)**
  - **IDE:** Open the `E-learning` project in IntelliJ IDEA or VS Code with Java extension — this is the fastest way to run.
  - **From PowerShell (project root = `E-learning`):**
    ```powershell
    javac -d out src\Main.java src\gui\*.java src\model\*.java src\service\*.java
    java -cp out Main
    ```
  - Running writes/reads serialized files under the relative `data/` directory (e.g. `data/users.dat`).

- **Big picture (architecture & data flow)**
  - This is a small Java Swing desktop application. UI lives in `src/gui/` (frames and dashboards).
  - Domain models live in `src/model/` (e.g. `User`, `Student`, `Instructor`, `Course`, `Module`, `Quiz`, `Question`, `Certificate`). All model classes implement `Serializable` and are persisted via Java serialization.
  - `DataService` (`src/service/DataService.java`) is the central data access/service class. It:
    - Loads and saves `Map<String,User>`, `Map<String,Course>`, and `List<Certificate>` to `data/*.dat` using `ObjectInputStream` / `ObjectOutputStream`.
    - Initializes sample data when storage is empty.
    - Is instantiated in `LoginFrame` and passed to `RegistrationFrame` / dashboards — i.e., it's treated as an application-scoped service but not enforced as a singleton.
  - UI entry point: `src/Main.java` sets the LookAndFeel and opens `LoginFrame` on the Swing EDT.

- **Project-specific conventions & patterns**
  - ID formats: user IDs are constructed like `student_<timestamp>` or `inst1` in sample data; courses often use `course_<uuid>` in the UI (`InstructorDashboard`).
  - Persistence: changing any model class structure (fields, class names, package) can break existing serialized `data/*.dat`. When modifying models, either delete `data/` or provide a migration strategy.
  - `DataService` performs synchronous file I/O on calls (constructor, registerUser, addCourse, etc.). UI code calls these methods directly (e.g., `RegistrationFrame.performRegistration` → `dataService.registerUser`). Be aware of potential UI blocking.
  - UI updates are performed on the Swing EDT (frames created using `SwingUtilities.invokeLater`). Keep long-running tasks off the EDT.

- **Important integration points / files**
  - `src/gui/LoginFrame.java` — instantiates `DataService`, authenticates users, and opens dashboards.
  - `src/service/DataService.java` — central persistence/business logic; reference this for data-related changes.
  - `src/gui/RegistrationFrame.java` — user creation flow; generates userId using `userType + System.currentTimeMillis()`.
  - `src/gui/InstructorDashboard.java` — course creation flow; courseId generated using UUID snippet.

- **When editing / extending the codebase**
  - If you modify model fields or signatures, remove `data/*.dat` before running to avoid serialization errors during development.
  - Prefer passing the same `DataService` instance to frames to keep state consistent. Avoid creating multiple `DataService` instances unless intentionally isolating state for tests.
  - For heavy I/O or CPU work (e.g., importing many resources), move work off the EDT (use a background thread / SwingWorker).

- **Examples & snippets from this repo**
  - Authenticate user: `dataService.authenticateUser(username, password)` — used in `LoginFrame.performLogin`.
  - Register user: `dataService.registerUser(user)` — used in `RegistrationFrame.performRegistration` and triggers `saveData()`.
  - Create course: `instructor.createCourse(course); dataService.addCourse(course);` — in `InstructorDashboard.createCourse`.

- **Known gotchas / notes**
  - No unit tests present — changes should be verified manually by running the app.
  - Data files are written with Java serialization: read/write compatibility is fragile across model changes and package renames.
  - There is no concurrency control in `DataService`. If you add multithreaded access, add synchronization or migrate to a safer persistence mechanism.

If any section is unclear or you want more detail (examples, run scripts, or a migration helper for `data/*.dat`), tell me which area to expand.  
Please review and tell me if you want additional examples or CI-friendly run scripts.
