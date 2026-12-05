---
name: implement-feature
description: "Implement a feature incrementally with tests and documentation. Use after requirements and acceptance criteria are sufficiently clear."
user-invocable: true
disable-model-invocation: false
---


# Implement feature

Inspect current code, applicable instructions, acceptance criteria, tests, and uncommitted changes. Create a short task list. Implement only the requested scope in small, reviewable increments.

- Follow repository architecture and coding standards.
- Add boundary validation, business-rule validation, error handling, and authorization where applicable.
- Add a new Flyway migration for schema changes; never edit an applied migration.
- Add unit and integration tests for behavior and edge cases.
- Update API/UI and documentation as required.
- Avoid unrelated refactors and new dependencies unless justified.
- Run relevant tests and `./mvnw clean verify`; fix failures introduced by the change.
- Review the diff for accidental changes, secrets, and regressions.

Stop for explicit approval before destructive data migrations, production changes, or external publishing. Report changed files, behavior, exact commands/results, and unverified checks.
