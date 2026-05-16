set @uap_app_id = '00000000-0000-0000-0000-000000000001';
set @uap_admin_role_id = '00000000-0000-0000-0000-000000000101';
set @uap_org_id = '00000000-0000-0000-0000-000000009001';

insert into t_uap_app (
    id, name, code, org_id, org_name, contacts, contacts_mobile,
    security_code, auth_code, status, version, url, remark, sort, ico,
    create_time, update_time
)
select
    @uap_app_id,
    'UAP统一授权认证服务中心',
    'uap',
    @uap_org_id,
    'UAP',
    'admin',
    '13800000000',
    'uapsec01',
    'uap-auth-code-0000000000000001',
    1,
    '1.0',
    'http://localhost:8443',
    'UAP local development application',
    1,
    null,
    now(),
    now()
where not exists (
    select 1 from t_uap_app where id = @uap_app_id or code = 'uap'
);

insert into t_uap_role (
    id, name, code, status, app_id, app_name, higher_role, higher_name,
    app_module_id, app_module_name, sort, remark, create_time, update_time
)
select
    @uap_admin_role_id,
    '系统管理员',
    'ADMIN',
    1,
    @uap_app_id,
    'UAP统一授权认证服务中心',
    null,
    null,
    null,
    null,
    1,
    'UAP local development administrator role',
    now(),
    now()
where not exists (
    select 1 from t_uap_role where id = @uap_admin_role_id or code = 'ADMIN'
);

insert into t_uap_user (
    id, name, login_name, passowrd, pwd_update_time, user_type, user_source,
    status, org_id, org_name, phone, address, email, dn, remark,
    is_delete, birthday, create_time, update_time, id_number,
    face_auth, isvp_auth, profile
)
select
    seed.id,
    seed.name,
    seed.login_name,
    '{noop}admin123',
    now(),
    2,
    1,
    1,
    @uap_org_id,
    'UAP',
    null,
    null,
    null,
    null,
    'UAP local development administrator',
    0,
    null,
    now(),
    now(),
    null,
    null,
    null,
    null
from (
    select '00000000-0000-0000-0000-000000001001' as id, '超级管理员' as name, 'sadmin' as login_name
    union all
    select '00000000-0000-0000-0000-000000001002' as id, '系统管理员' as name, 'admin' as login_name
    union all
    select '00000000-0000-0000-0000-000000001003' as id, '王大锤' as name, 'wangdachui' as login_name
) seed
where not exists (
    select 1 from t_uap_user u where u.id = seed.id or u.login_name = seed.login_name
);

insert into t_uap_user_role (id, user_id, role_id)
select seed.id, seed.user_id, @uap_admin_role_id
from (
    select '00000000-0000-0000-0000-000000002001' as id, '00000000-0000-0000-0000-000000001001' as user_id
    union all
    select '00000000-0000-0000-0000-000000002002' as id, '00000000-0000-0000-0000-000000001002' as user_id
    union all
    select '00000000-0000-0000-0000-000000002003' as id, '00000000-0000-0000-0000-000000001003' as user_id
) seed
where exists (
    select 1 from t_uap_user u where u.id = seed.user_id
)
and exists (
    select 1 from t_uap_role r where r.id = @uap_admin_role_id
)
and not exists (
    select 1
    from t_uap_user_role ur
    where ur.user_id = seed.user_id
      and ur.role_id = @uap_admin_role_id
);
