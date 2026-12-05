---
applyTo: "**/*.sql, **/db/migration/**, **/*Repository.java"
---
PostgreSQL is the default database and Flyway is the only schema migration mechanism. Never edit an applied migration; add a new versioned migration. Prefer explicit constraints, indexes based on queries, bounded queries, pagination, and projections where appropriate. Avoid N+1 queries and long transactions. Destructive or data-loss migrations require explicit approval and a recovery plan.
