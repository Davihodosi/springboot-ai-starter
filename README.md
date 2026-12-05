# Spring Boot AI Starter

A reusable, opinionated GitHub repository template for VS Code + GitHub Copilot Agent Mode.

## Defaults

- Java 21 LTS
- Spring Boot 4.1.0 (pin and update deliberately)
- Maven, Spring MVC, Spring Data JPA, PostgreSQL, Flyway
- Modular monolith; package by business feature
- Docker Compose for local development
- Docker image + Helm chart for Kubernetes deployment
- GitHub Actions for verification and GHCR image publishing
- Copilot custom instructions, specialist agents, and agent skills

> This is a starter, not a production security certification. Review authentication, authorization, privacy, threat model, backup, monitoring, and operational requirements for each application.

## Quick start

1. Create a repository from this template.
2. Rename the Maven artifact and Java package from `com.example.application` to your own values.
3. Update `settings.xml` only if you want to rename the root project; update `pom.xml` coordinates and the Docker/Helm image name as appropriate.
4. Copy `.env.example` to `.env` and set a strong local database password.
5. Run `./mvnw spring-boot:run` or `docker compose up --build`.
6. Open `http://localhost:8080/actuator/health` and sign in at `http://localhost:8080/login` before using the task API.
7. In VS Code, install the recommended extensions and open Copilot Chat in **Agent** mode.

Windows PowerShell: use `mvnw.cmd` instead of `./mvnw`. The wrapper downloads Maven on first use; a JDK and network access to Maven Central are required.

## Authentication and account provisioning

Task endpoints require a database-backed account and use Spring Security form login with server-side sessions. CSRF protection remains enabled for state-changing requests. Task records are scoped to their owner; a user cannot read, change, or delete another account's tasks. There is no public registration endpoint, seeded account, or default credential.

Provision accounts out of band through an approved database administration process. Store a BCrypt-encoded password in `app_users.password_hash`, use a role such as `USER`, and do not place plaintext passwords, hashes, or database credentials in Git, Helm values, or container images. An authorized database operator can use a statement like this after replacing the placeholders with approved values:

```sql
INSERT INTO app_users (id, username, password_hash, role, enabled)
VALUES (gen_random_uuid(), '<username>', '<BCrypt hash from trusted tooling>', 'USER', TRUE);
```

The owner migration is additive and leaves pre-existing tasks with a null owner so they are not exposed to newly authenticated users. If a database already contains tasks, review and explicitly assign those rows to the correct account before restoring access; the application does not guess an owner or reassign existing data automatically.

The Helm deployment activates the `prod` Spring profile. It sets an HttpOnly, SameSite=Lax, Secure `__Host-SESSION` cookie; expose production traffic only through HTTPS.

## Copilot workflow

- Always-on standards: `.github/copilot-instructions.md`
- Path-specific standards: `.github/instructions/*.instructions.md`
- Specialist agents: `.github/agents/*.agent.md`
- Reusable workflows: `.github/skills/*/SKILL.md`
- Legacy prompt-file compatibility: `.github/prompts/*.prompt.md` (see note below)

Recommended first request in a new project:

> Act as engineering-lead. Inspect this repository, identify placeholders and risks, and propose a prioritized implementation backlog. Do not make broad changes until you have reported the plan. Then implement approved tasks incrementally, run verification, and delegate independent review where available.

### Important: prompt files vs skills

Agent skills are the canonical reusable workflow format in this template. Current VS Code/Copilot documentation recommends skills for Copilot-harness workflows; prompt files are retained only as compatibility examples for Local-harness workflows. Use `/plan-feature`, `/implement-feature`, `/debug-application`, `/review-code`, and `/prepare-release` as skills where supported.

## Commands

```bash
./mvnw clean verify
./mvnw spring-boot:run
cp .env.example .env
docker compose up --build
docker compose down
# Destructive to local database volume; confirm before running:
docker compose down -v
```

## Docker image publishing

The `publish-image.yml` workflow builds and publishes to GitHub Container Registry on pushes to `main` and version tags. It uses the repository's `GITHUB_TOKEN`; configure package visibility in GitHub as required. No Docker Hub credentials are needed.

## Kubernetes / Helm

```bash
helm lint deploy/helm/springboot-app
helm template my-app deploy/helm/springboot-app \
  --set image.repository=ghcr.io/OWNER/REPOSITORY \
  --set image.tag=TAG
```

Before deploying, create a Kubernetes Secret containing `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`, then configure `secretName` in Helm values. Do not commit real secrets.

## Repository template setup checklist

- [ ] Replace `com.example.application` and `springboot-ai-starter` placeholders.
- [ ] Choose the exact Spring Boot patch version and Java runtime policy.
- [ ] Decide whether the application needs Spring Security; configure auth and authorization explicitly.
- [ ] Review CORS, CSRF, session, and API authentication requirements.
- [ ] Configure production database, TLS, backups, restore tests, and migration policy.
- [ ] Configure GitHub branch protection and required status checks.
- [ ] Configure GitHub environment approvals for production.
- [ ] Set image repository and Helm values for each environment.
- [ ] Review resource requests/limits, ingress, network policies, autoscaling, observability, and alerting.
- [ ] Review all third-party GitHub Actions and pin them to verified commit SHAs for hardened production use.

## Architecture

See `docs/architecture/overview.md` and `docs/decisions/0001-modular-monolith.md`.
