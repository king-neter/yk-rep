insert into t_uap_app (id, name, code, security_code, auth_code, status, url, create_time)
values ('00000000-0000-0000-0000-000000000001', 'UAP', 'uap', 'uapsec01', 'uap-auth-code-0000000000000001', 1, 'http://localhost:8443', current_timestamp);

insert into t_uap_role (id, name, code, status, app_id, app_name, create_time)
values ('00000000-0000-0000-0000-000000000101', 'Administrator', 'ADMIN', 1, '00000000-0000-0000-0000-000000000001', 'UAP', current_timestamp);

insert into t_uap_user (
    id, name, login_name, passowrd, pwd_update_time, user_type, user_source,
    status, org_id, org_name, is_delete, create_time
)
values (
    '00000000-0000-0000-0000-000000001001', 'CAS Demo User', 'casuser', '{noop}Mellon',
    current_timestamp, 2, 1, 1, '00000000-0000-0000-0000-000000009001', 'UAP', 0, current_timestamp
);

insert into t_uap_user_role (id, user_id, role_id)
values ('00000000-0000-0000-0000-000000002001', '00000000-0000-0000-0000-000000001001', '00000000-0000-0000-0000-000000000101');
