---
applyTo: ".github/workflows/**"
---
Use least-privilege workflow permissions, pin third-party actions to verified full commit SHAs for hardened production repositories, avoid printing secrets, and scope secrets to environments/jobs that need them. Separate verification from publishing/deployment. Use concurrency controls where duplicate runs could conflict. Never auto-deploy production without environment protection and approval.
