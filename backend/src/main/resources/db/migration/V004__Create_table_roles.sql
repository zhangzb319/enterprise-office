CREATE TABLE app.roles(
  id bigint GENERATED ALWAYS AS IDENTITY,
  name text NOT NULL,
  code text NOT NULL,
  description text NOT NULL,
  status text NOT NULL DEFAULT 'ACTIVE',
  created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
  
  CONSTRAINT pk_roles PRIMARY KEY (id),
  
  CONSTRAINT uk_roles_code UNIQUE (code),
  
  CONSTRAINT chk_roles_name
      CHECK (name = btrim(name) AND length(name) BETWEEN 2 AND 64),
      
  CONSTRAINT chk_roles_code_length
      CHECK (code = btrim(code) AND length(code) BETWEEN 2 AND 64),
      
  CONSTRAINT chk_roles_code_format
      CHECK (code ~ '^[A-Z][A-Z0-9_]{1,63}$'),
      
  CONSTRAINT chk_roles_description
      CHECK (description = btrim(description) AND length(description) BETWEEN 2 AND 512),
      
  CONSTRAINT chk_roles_status
      CHECK (status IN ('ACTIVE', 'DISABLED'))
);