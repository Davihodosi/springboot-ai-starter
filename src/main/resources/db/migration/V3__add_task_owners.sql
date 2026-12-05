ALTER TABLE tasks
    ADD COLUMN owner_id UUID;

ALTER TABLE tasks
    ADD CONSTRAINT fk_tasks_owner
        FOREIGN KEY (owner_id) REFERENCES app_users (id);

CREATE INDEX idx_tasks_owner_created_at ON tasks (owner_id, created_at DESC);
