CREATE TABLE projects (
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    name        VARCHAR(150)    NOT NULL,
    description TEXT,
    status      VARCHAR(20)     NOT NULL,
    owner_id    BIGINT          NOT NULL,
    created_at  DATETIME        NOT NULL,
    updated_at  DATETIME,

    CONSTRAINT pk_projects PRIMARY KEY (id),
    CONSTRAINT fk_projects_owner
        FOREIGN KEY (owner_id)
        REFERENCES users (id)
        ON DELETE RESTRICT
);

CREATE INDEX idx_projects_owner_id ON projects (owner_id);