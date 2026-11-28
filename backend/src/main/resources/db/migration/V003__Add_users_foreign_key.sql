ALTER TABLE app.users
    ADD CONSTRAINT fk_users_dept
    FOREIGN KEY (dept_id) REFERENCES app.departments (id)
    ON DELETE RESTRICT;
