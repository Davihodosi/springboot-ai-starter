# Architecture overview

## Default shape

This starter is a modular monolith. The sample `tasks` feature demonstrates a vertical slice:

- `controller`: HTTP contract and request/response mapping
- `service`: use-case/business logic and transaction boundary
- `repository`: persistence access
- `dto`: transport contracts
- `model`: JPA persistence model

As the application grows, add cohesive feature packages rather than large global `controller`, `service`, and `repository` packages. Cross-feature dependencies should be explicit and narrow.

## Runtime dependencies

- Spring Boot application
- PostgreSQL database
- Flyway migrations
- Actuator health endpoints

## Configuration

Configuration is supplied through environment variables. Local defaults are for development only. Production credentials must come from a secret manager or Kubernetes Secret. Hibernate validates the Flyway-managed schema.

## Deployment

Docker Compose is the local path. The same application image is deployable to Kubernetes via Helm. The image is stateless; PostgreSQL persistence is external to the application container.

## Security decisions

The sample exposes a minimal demo API and health endpoints. It intentionally does not pretend to provide a complete authentication/authorization policy. Add and test the identity provider, authentication mechanism, authorization rules, CSRF/CORS policy, and rate limiting required by each application before production.
