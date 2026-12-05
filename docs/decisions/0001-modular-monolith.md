# ADR-0001: Start with a modular monolith

- Status: Accepted
- Date: 2026-12-05

## Context

New applications need a simple deployment model and clear internal boundaries. Premature distribution increases operational and development complexity.

## Decision

Start as a modular monolith organized by business feature. Extract services only when independent scaling, ownership, deployment cadence, fault isolation, or regulatory boundaries justify the cost.

## Consequences

- One deployable unit and straightforward local development.
- Strong in-process module boundaries remain important.
- Database ownership and cross-module dependencies must be managed deliberately.
- Future extraction should be driven by evidence, not fashion.
