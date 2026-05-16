create table t_uap_user (
    id varchar(36) primary key,
    name varchar(100),
    login_name varchar(40) not null,
    passowrd varchar(40) not null,
    pwd_update_time timestamp not null default current_timestamp,
    user_type int not null default 2,
    user_source int default 1,
    status int not null default 1,
    org_id varchar(36) not null,
    org_name varchar(100) not null,
    is_delete int not null default 0,
    create_time timestamp not null default current_timestamp,
    update_time timestamp
);

create table t_uap_app (
    id varchar(36) primary key,
    name varchar(100) not null,
    code varchar(40) not null,
    security_code varchar(8) not null,
    auth_code varchar(32) not null,
    status int not null default 1,
    url varchar(100) not null,
    create_time timestamp not null default current_timestamp,
    update_time timestamp
);

create table t_uap_role (
    id varchar(36) primary key,
    name varchar(100) not null,
    code varchar(20) not null,
    status int not null default 1,
    app_id varchar(36) not null,
    app_name varchar(100) not null,
    create_time timestamp not null default current_timestamp,
    update_time timestamp
);

create table t_uap_user_role (
    id varchar(36) primary key,
    user_id varchar(36) not null,
    role_id varchar(36) not null
);
