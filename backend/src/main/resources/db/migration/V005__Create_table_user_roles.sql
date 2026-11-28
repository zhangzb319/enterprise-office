CREATE TABLE app.user_roles(
  user_id bigint NOT NULL,
  role_id bigint NOT NULL,
  created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  
  CONSTRAINT pk_user_roles PRIMARY KEY (user_id, role_id),

  CONSTRAINT fk_user_roles_user
      FOREIGN KEY (user_id) REFERENCES app.users (id)
      ON DELETE RESTRICT,
      
  CONSTRAINT fk_user_roles_role
      FOREIGN KEY (role_id) REFERENCES app.roles (id)
      ON DELETE RESTRICT
);

CREATE INDEX idx_user_roles_role_id
    ON app.user_roles (role_id);