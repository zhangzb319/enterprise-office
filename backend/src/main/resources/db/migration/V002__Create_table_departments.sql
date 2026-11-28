CREATE TABLE app.departments(
  id bigint GENERATED ALWAYS AS IDENTITY,
  name text NOT NULL,
  parent_id bigint,
  leader_id bigint,
  status text NOT NULL DEFAULT 'ACTIVE',
  created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  deleted_at timestamptz,

  CONSTRAINT pk_departments PRIMARY KEY (id),

  CONSTRAINT chk_departments_name_length
      CHECK (name = btrim(name) AND length(name) BETWEEN 2 AND 64),

  CONSTRAINT fk_departments_parent
      FOREIGN KEY (parent_id) REFERENCES app.departments (id)
      ON DELETE RESTRICT,

  CONSTRAINT chk_departments_parent_not_self
      CHECK (parent_id <> id),

  CONSTRAINT fk_departments_leader
      FOREIGN KEY (leader_id) REFERENCES app.users (id)
      ON DELETE RESTRICT,

  CONSTRAINT chk_departments_status
      CHECK (status IN ('ACTIVE', 'DISABLED'))
);

CREATE UNIQUE INDEX idx_departments_parent_name
    ON app.departments (parent_id, name) NULLS NOT DISTINCT
    WHERE deleted_at IS NULL;

CREATE INDEX idx_departments_leader_id
    ON app.departments (leader_id) WHERE deleted_at IS NULL;
