CREATE TABLE IF NOT EXISTS user_passwords (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    CONSTRAINT user_passwords_user_id_unique UNIQUE (user_id),
    CONSTRAINT user_passwords_user_id_fk FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS user_passwords_user_id_idx ON user_passwords (user_id);
