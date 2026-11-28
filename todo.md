# TODO

## 2. 部门父子关系需防多级循环引用

- 现状：`app.sys_department` 仅有 `CHECK (parent_id <> id)`，只能拦住「自己指向自己」
- 问题：`A -> B -> A` 这类多级循环仍可写入，查询部门树时会死循环
- 方案：CHECK 约束无法实现，需在应用层设置/修改上级时做环检测（递归 CTE 查祖先链），或使用 `BEFORE UPDATE` 触发器
- 涉及文件：`backend/src/main/resources/db/migration/V002__Create_table_sys_department.sql`

## 3. updated_at 不会自动更新

- 现状：`sys_user`、`sys_department` 的 `updated_at` 只有 `DEFAULT CURRENT_TIMESTAMP`，仅在 INSERT 时生效
- 问题：UPDATE 后时间戳保持不变
- 方案（二选一）：
  - DB 触发器：`BEFORE UPDATE` 时将 `NEW.updated_at` 置为 `now()`（对直接 SQL 和手工改库同样生效，更可靠）
  - MyBatis-Plus `MetaObjectHandler` 自动填充（仅覆盖经由 Mapper 的更新）
- 涉及文件：`V001__Create_table_sys_user.sql`、`V002__Create_table_sys_department.sql`
