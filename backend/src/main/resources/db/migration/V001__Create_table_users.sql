CREATE SCHEMA IF NOT EXISTS app;

CREATE TABLE app.users(
  id bigint GENERATED ALWAYS AS IDENTITY,
  dept_id bigint,
  employee_no text NOT NULL,
  username text NOT NULL,
  password_hash text NOT NULL,
  real_name text,
  avatar text,
  nickname text,
  email text,
  phone_no text,
  job_title text,
  status text NOT NULL DEFAULT 'ACTIVE',
  created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  deleted_at timestamptz,

  CONSTRAINT pk_users PRIMARY KEY (id),

  CONSTRAINT chk_users_employee_no_format
      CHECK (length(btrim(employee_no)) = 8 AND employee_no ~'^[a-zA-Z0-9_]+$'),

  CONSTRAINT chk_users_username_length
      CHECK (length(username) BETWEEN 3 AND 64),
  CONSTRAINT chk_users_username_format
      CHECK (username ~ '^[a-zA-Z0-9_]+$'),

  CONSTRAINT chk_users_password_hash_length
      CHECK (length(password_hash) BETWEEN 60 AND 255),

  CONSTRAINT chk_users_real_name_length
      CHECK (real_name = btrim(real_name) AND length(real_name) BETWEEN 2 AND 64),

  CONSTRAINT chk_users_avatar_length
      CHECK (avatar = btrim(avatar) AND length(avatar) BETWEEN 2 AND 512),

  CONSTRAINT chk_users_nickname_length
      CHECK (nickname = btrim(nickname) AND length(nickname) BETWEEN 1 AND 64),

  CONSTRAINT chk_users_email_length
      CHECK (email = btrim(email) AND length(email) BETWEEN 5 AND 254),

  CONSTRAINT chk_users_phone_no_length
      CHECK (phone_no = btrim(phone_no) AND length(phone_no) BETWEEN 5 AND 32),

  CONSTRAINT chk_users_job_title_length
      CHECK (job_title = btrim(job_title) AND length(job_title) BETWEEN 2 AND 64),

  CONSTRAINT chk_users_status
      CHECK (status IN ('ACTIVE', 'DISABLED', 'LOCKED'))
);

CREATE UNIQUE INDEX idx_users_username
    ON app.users (username) WHERE deleted_at IS NULL;
CREATE UNIQUE INDEX idx_users_employee_no
    ON app.users (employee_no) WHERE deleted_at IS NULL;
CREATE UNIQUE INDEX idx_users_email
    ON app.users (email) WHERE deleted_at IS NULL;
CREATE UNIQUE INDEX idx_users_phone_no
    ON app.users (phone_no) WHERE deleted_at IS NULL;

CREATE INDEX idx_users_dept_id
    ON app.users (dept_id) WHERE deleted_at IS NULL;
