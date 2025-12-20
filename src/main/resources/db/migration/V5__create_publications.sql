CREATE TABLE IF NOT EXISTS publications (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(2000) NOT NULL,
    author_id UUID NOT NULL,
    demo_id UUID NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    deleted_at TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT publications_demo_id_unique UNIQUE (demo_id),
    CONSTRAINT publications_author_id_fk FOREIGN KEY (author_id) REFERENCES authors (id) ON DELETE CASCADE,
    CONSTRAINT publications_demo_id_fk FOREIGN KEY (demo_id) REFERENCES demo_entities (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS publications_author_id_idx ON publications (author_id);
CREATE INDEX IF NOT EXISTS publications_demo_id_idx ON publications (demo_id);
CREATE INDEX IF NOT EXISTS publications_created_at_idx ON publications (created_at);
