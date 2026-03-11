CREATE TABLE tasks (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    title          VARCHAR(200) NOT NULL,
    description    TEXT,
    status         VARCHAR(20)  NOT NULL,
    priority       VARCHAR(20)  NOT NULL,
    due_date       DATE,
    project_id     BIGINT       NOT NULL,
    assigned_to_id BIGINT,
    created_at     DATETIME     NOT NULL,
    updated_at     DATETIME,

    CONSTRAINT pk_tasks PRIMARY KEY (id),
    CONSTRAINT fk_tasks_project
        FOREIGN KEY (project_id)
        REFERENCES projects (id)
        ON DELETE CASCADE,
    CONSTRAINT fk_tasks_assigned_to
        FOREIGN KEY (assigned_to_id)
        REFERENCES users (id)
        ON DELETE SET NULL
);

CREATE INDEX idx_tasks_project_id    ON tasks (project_id);
CREATE INDEX idx_tasks_assigned_to   ON tasks (assigned_to_id);