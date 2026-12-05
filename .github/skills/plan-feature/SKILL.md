---
name: plan-feature
description: "Plan a feature safely and produce an implementation-ready design. Use when requirements are new, unclear, or cross-cutting."
user-invocable: true
disable-model-invocation: false
---


# Plan feature

Inspect the repository, existing architecture, relevant docs, tests, and current Git changes. Do not edit implementation files during planning.

For the request, produce:
1. Outcome and user-facing behavior.
2. Assumptions and questions that materially affect correctness.
3. Acceptance criteria in testable language.
4. Affected modules/files and dependencies.
5. API/UI and persistence changes, including Flyway migration outline.
6. Security, privacy, performance, concurrency, and operational risks.
7. Incremental implementation tasks in dependency order.
8. Unit/integration/regression test strategy.
9. Rollout, compatibility, and rollback considerations.

Default to the existing modular-monolith architecture. Ask only one focused question if an essential decision cannot be safely assumed. Otherwise state assumptions explicitly.
