# Kubernetes deployment

The Helm chart in `../helm/springboot-app` is the source of truth for Kubernetes resources in this starter. This avoids maintaining duplicate raw manifests and Helm templates.

Render plain Kubernetes YAML for review or GitOps tooling:

```bash
helm lint ../helm/springboot-app
helm template my-app ../helm/springboot-app \
  --set image.repository=ghcr.io/OWNER/REPOSITORY \
  --set image.tag=VERSION > rendered.yaml
```

Create the database Secret out-of-band (or use your platform's external-secret integration). The Secret must contain `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`. Never commit real values or rendered Secret manifests.

The chart deliberately does not install or manage PostgreSQL. Use a managed database or a separately operated database platform with backups, restore testing, monitoring, and an agreed upgrade policy.
