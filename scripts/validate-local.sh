#!/usr/bin/env bash
set -euo pipefail

./mvnw --batch-mode --no-transfer-progress clean verify
if command -v docker >/dev/null 2>&1; then
  docker build -t springboot-ai-starter:local .
  docker compose config --quiet
else
  echo "Docker not installed; skipped image and Compose validation." >&2
fi
if command -v helm >/dev/null 2>&1; then
  helm lint deploy/helm/springboot-app
  helm template local-test deploy/helm/springboot-app >/dev/null
else
  echo "Helm not installed; skipped Helm validation." >&2
fi
