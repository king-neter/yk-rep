# UAP Server

UAP Server is a CAS overlay based single sign-on server with UAP database-backed
authentication customizations.

- Backend: Spring Boot `3.4.4`, JDK `21`
- CAS server: Apereo CAS `7.2.2`
- CAS endpoints: `/login`, `/logout`, `/serviceValidate`, `/p3/serviceValidate`
- Frontend sibling project: `../../frontend-repository`
- Build output: `target/uap-server.tar.gz`
- Maven local repository: `D:\Local_Repository`

`uap-server.war` is a Spring Boot executable WAR with embedded Tomcat. Production
deployment should run it with `java -jar` and external configuration files. Do
not deploy it as a traditional WAR inside a standalone Tomcat container.

## Backend

Build:

```bash
mvn clean package -DskipTests
```

When building all backend modules from `../pom.xml`, run:

```bash
cd ..
mvn clean package -DskipTests
```

The deployment package contains the executable CAS overlay WAR, externalized
configuration, and scripts:

```text
target/uap-server.tar.gz
  uap-server/
    uap-server.war
    config/
      application.yml
      log4j2.xml
      services/
    bin/
```

Run after extracting:

```bash
tar -xf target/uap-server.tar.gz -C target
target/uap-server/bin/run.sh
```

The startup scripts load external application and logging configuration:

```text
--spring.config.location=file:./config/
--logging.config=file:./config/log4j2.xml
```

IDEA main class:

```text
org.apereo.cas.web.CasWebApplication
```

Default backend address:

```text
http://localhost:8443
```

## Database

Login users are loaded from MySQL instead of `application.yml`. Create the
database and application user with an administrator account:

```text
src/main/resources/db/mysql/uap-database-user.sql
```

Replace `replace-with-uap-password` with the deployment password before
executing the script. Then create the UAP tables with:

```text
src/main/resources/db/mysql/uap_mysql_schema.sql
```

For local development, initialize the UAP application, administrator role and
test administrator users with:

```text
src/main/resources/db/mysql/uap-dev-login-user.sql
```

Runtime database and Redis settings are read from environment variables:

```text
UAP_DB_URL
UAP_DB_USERNAME
UAP_DB_PASSWORD
UAP_REDIS_HOST
UAP_REDIS_PORT
UAP_REDIS_PASSWORD
UAP_REDIS_DATABASE
```

Default service addresses are:

```text
MySQL: jdbc:mysql://192.168.176.130:3306/uap
Redis: 192.168.176.130:7890
```

## Frontend

```bash
cd ../../frontend-repository
npm install
npm run dev
```

Default frontend address:

```text
http://localhost:5173/login
```

## CAS Protocol

Validate service ticket:

```http
GET http://localhost:8443/serviceValidate?service=http://localhost:3000&ticket=ST-xxx
```

Login starts at:

```text
http://localhost:8443/login?service=http://localhost:3000
```

The CAS webflow handles credentials and issues service tickets for configured
services.

## Test Accounts

Local test accounts are inserted only in test resources. Runtime accounts must
be created in `t_uap_user` and `t_uap_user_attribute`.

For local development, run `src/main/resources/db/mysql/uap-dev-login-user.sql`
to create `admin` / `admin123`.
