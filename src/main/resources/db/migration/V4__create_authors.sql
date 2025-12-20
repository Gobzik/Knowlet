CREATE TABLE IF NOT EXISTS authors (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    CONSTRAINT authors_user_id_fk FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS authors_user_id_idx ON authors (user_id);
