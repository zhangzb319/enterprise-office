CREATE OR REPLACE FUNCTION app.set_updated_at()
RETURNS trigger
LANGUAGE plpgsql
AS $$
BEGIN 
    NEW.updated_at := CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$;

CREATE TRIGGER trg_users_set_updated_at
  BEFORE UPDATE ON app.users
  FOR EACH ROW
  WHEN (OLD.* IS DISTINCT FROM NEW.*)
  EXECUTE FUNCTION app.set_updated_at();

CREATE TRIGGER trg_departments_set_updated_at
  BEFORE UPDATE ON app.departments
  FOR EACH ROW
  WHEN (OLD.* IS DISTINCT FROM NEW.*)
  EXECUTE FUNCTION app.set_updated_at();
  
CREATE TRIGGER trg_roles_set_updated_at
  BEFORE UPDATE ON app.roles
  FOR EACH ROW
  WHEN (OLD.* IS DISTINCT FROM NEW.*)
  EXECUTE FUNCTION app.set_updated_at();