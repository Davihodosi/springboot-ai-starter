# ADR-0002: Flyway owns schema evolution

- Status: Accepted
- Date: 2026-12-05

## Decision

All shared environment schema changes are versioned Flyway migrations. Hibernate uses `ddl-auto=validate`; automatic schema mutation is prohibited outside disposable experiments.

## Consequences

- Schema changes are reviewable and repeatable.
- Applied migrations are immutable; corrections require a new migration.
- Destructive changes require explicit approval and a recovery strategy.
