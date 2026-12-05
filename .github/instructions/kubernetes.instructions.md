---
applyTo: "**/deploy/kubernetes/**, **/deploy/helm/**, **/*.yaml"
---
For Kubernetes resources, use least privilege, non-root security contexts, read-only root filesystem where feasible, dropped Linux capabilities, resource requests/limits, probes, rolling updates, and externalized secrets. Never commit real credentials. Keep Helm templates valid and configurable. Do not make destructive cluster changes or deploy to production without explicit approval.
