CREATE TABLE IF NOT EXISTS demo_entities (
    id UUID PRIMARY KEY,
    demo_path VARCHAR(500) UNIQUE,
    description VARCHAR(1000),
    long_description TEXT,
    auth_integrated BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    deleted_at TIMESTAMP WITHOUT TIME ZONE
);

CREATE INDEX IF NOT EXISTS demo_entities_demo_path_idx ON demo_entities (demo_path);
CREATE INDEX IF NOT EXISTS demo_entities_created_at_idx ON demo_entities (created_at);
