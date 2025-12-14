# Remaining Work And Known Issues

This project is functional for basic demonstrations, but the following items remain or would improve the codebase substantially:

- Certificates:
  - Better UI for students to download/export certificates (PDF generation).
  - Instructor-issued certificates and revocation.
  - Signed certificates or simple image exports.

- Quizzes:
  - Timer enforcement for timed quizzes.
  - Better editor UI for questions and answers (batch import works but is limited).
  - Randomized question/answer ordering and partial credit support.
  - Per-question feedback after submission.

- Tests & Reliability:
  - Unit tests for `DataService` and key model behaviors.
  - Migrate from Java serialization to JSON/DB for data migration safety.

- UX & Polish:
  - Responsive UI layout fixes and accessibility improvements.
  - Error reporting and input validation improvements.
