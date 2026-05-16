create database if not exists uap default character set utf8mb4 collate utf8mb4_0900_ai_ci;

set @uap_password = 'replace-with-uap-password';

set @create_user = concat('create user if not exists ''uap''@''%'' identified by ', quote(@uap_password));
prepare create_user_stmt from @create_user;
execute create_user_stmt;
deallocate prepare create_user_stmt;

grant select, insert, update, delete on uap.* to 'uap'@'%';
flush privileges;
