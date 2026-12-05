CREATE TABLE app_users (
    id UUID PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'USER',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_app_users_username_nonblank CHECK (length(trim(username)) > 0),
    CONSTRAINT chk_app_users_role_nonblank CHECK (length(trim(role)) > 0)
);
