---
applyTo: "**/*.java"
---
Follow the repository engineering contract. Use constructor injection, cohesive feature-oriented packages, DTOs at transport boundaries, explicit validation, and centralized exception handling. Keep controllers thin and business rules in services/domain types. Avoid field injection, static mutable state, broad catch blocks, and premature abstractions. Add/adjust tests for behavior changes. Do not expose persistence entities through APIs.
