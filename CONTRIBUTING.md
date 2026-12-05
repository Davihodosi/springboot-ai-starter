# Contributing

1. Create a focused branch from `main`.
2. Describe the user-visible outcome and acceptance criteria.
3. Keep changes small and feature-oriented.
4. Add/update tests and Flyway migrations as appropriate.
5. Run `./mvnw clean verify` before opening a PR.
6. Update documentation and ADRs for meaningful architectural changes.
7. Never commit secrets, local `.env`, build outputs, or production data.
8. Request review; merge only after required checks pass.

Use Conventional Commits where practical: `feat:`, `fix:`, `docs:`, `test:`, `refactor:`, `build:`, `ci:`.
