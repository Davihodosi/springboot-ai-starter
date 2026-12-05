---
name: plan-feature
description: "LEGACY compatibility copy. Prefer the .github/skills/plan-feature/SKILL.md workflow in Copilot Agent Mode."
agent: agent
---

> Compatibility copy only. The canonical workflow is `.github/skills/plan-feature/SKILL.md`.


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
