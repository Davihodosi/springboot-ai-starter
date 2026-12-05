---
name: debug-application
description: "LEGACY compatibility copy. Prefer the .github/skills/debug-application/SKILL.md workflow in Copilot Agent Mode."
agent: agent
---

> Compatibility copy only. The canonical workflow is `.github/skills/debug-application/SKILL.md`.


# Debug application

Treat the issue as a root-cause investigation, not a guessing exercise.

1. Reproduce the failure where possible and capture exact error/log evidence.
2. Trace the relevant request, service, persistence, configuration, and infrastructure paths.
3. Identify the root cause and distinguish it from symptoms.
4. Propose the smallest reliable correction.
5. Implement the fix and add a regression test that fails before the fix.
6. Run targeted tests, then broader verification when practical.
7. Review for side effects and update documentation if behavior/configuration changed.

Do not suppress exceptions, weaken validation/security, or delete tests to hide the failure. If reproduction is impossible, clearly label the diagnosis as a hypothesis and state what evidence is missing.
