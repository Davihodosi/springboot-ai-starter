---
name: review-code
description: "LEGACY compatibility copy. Prefer the .github/skills/review-code/SKILL.md workflow in Copilot Agent Mode."
agent: agent
---

> Compatibility copy only. The canonical workflow is `.github/skills/review-code/SKILL.md`.


# Review code

Review the current diff and surrounding code independently. Do not modify files.

Inspect correctness, edge cases, security, authorization, input validation, error handling, transaction boundaries, concurrency, query efficiency, migrations, API compatibility, test quality, configuration, logging/privacy, Docker, Kubernetes, and documentation.

Report findings by severity:
- BLOCKER: likely exploitable, data-loss, or severe correctness issue.
- HIGH: must fix before release.
- MEDIUM: should fix or explicitly accept.
- LOW: improvement.

Each finding must include file/line, concrete failure scenario, impact, and recommended fix. Separate confirmed findings from questions and speculative risks. State review limits; source review is not a full security audit.
