---
applyTo: "**/Dockerfile, **/*.dockerfile, **/compose*.yml, **/compose*.yaml, **/.dockerignore"
---
Use multi-stage builds, a minimal maintained runtime image, non-root execution, immutable tags in production, and no embedded secrets. Keep runtime configuration external. Ensure graceful shutdown and health checks. Compose is for local development; do not add privileged containers or host networking without a documented need. Never run volume-destroying commands without approval.
