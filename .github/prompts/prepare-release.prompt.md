---
name: prepare-release
description: "LEGACY compatibility copy. Prefer the .github/skills/prepare-release/SKILL.md workflow in Copilot Agent Mode."
agent: agent
---

> Compatibility copy only. The canonical workflow is `.github/skills/prepare-release/SKILL.md`.


# Prepare release

Do not deploy, publish, tag, or change production resources. Perform a release-readiness assessment.

1. Inspect release diff, versioning, changelog, and pending migrations.
2. Run `./mvnw clean verify`.
3. Run available static analysis and dependency vulnerability checks.
4. Build the Docker image locally if Docker is available.
5. Validate Compose configuration.
6. Run `helm lint` and `helm template` if Helm is available.
7. Check non-root runtime, probes, resource requests/limits, secret handling, and graceful shutdown.
8. Check workflow permissions, environment approvals, and image tags.
9. Confirm docs and operational/rollback instructions are current.
10. Produce a go/no-go report with evidence, blockers, risks, and unverified items.

Never report a check as passed unless it was executed. Flag any destructive migration or production action for explicit human approval.
