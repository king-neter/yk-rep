# UAP SSO

UAP SSO backend is a Spring Boot based single sign-on server with REST-first APIs.

- Backend: Spring Boot `3.4.4`, JDK `21`
- CAS compatibility: `/login`, `/serviceValidate`, `/p3/serviceValidate`
- API login: `/api/sso/login`
- Frontend sibling project: `../../frontend-repository`
- Build output: `target/uap-server.tar.gz`
- Maven local repository: `D:\Local_Repository`

## Backend

Build:

```bash
mvn clean package -DskipTests
```

The module includes `.mvn/maven.config`, so Maven uses `D:\Local_Repository`
without requiring `-Dmaven.repo.local` on every command.

The deployment package separates the application jar, runtime dependencies,
configuration, and scripts:

```text
target/uap-server.tar.gz
  uap-server/
    uap-server.jar
    lib/
    config/
    bin/
```

Run after extracting:

```bash
tar -xf target/uap-server.tar.gz -C target
target/uap-server/bin/run.sh start
```

IDEA main class:

```text
com.yqtek.uap.server.UapServerApplication
```

Default backend address:

```text
http://localhost:8443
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

## API

Login:

```http
POST http://localhost:8443/api/sso/login
Content-Type: application/json
```

```json
{
  "username": "casuser",
  "password": "Mellon",
  "service": "http://localhost:3000"
}
```

The response sets an HttpOnly `UAP_TGC` cookie. When `service` is supplied, the response includes a service ticket and `redirectUrl`.

Current user:

```http
GET http://localhost:8443/api/sso/me
```

Issue service ticket from an existing SSO session:

```http
POST http://localhost:8443/api/sso/service-ticket
Content-Type: application/json
```

```json
{
  "service": "http://localhost:3000"
}
```

Validate service ticket:

```http
GET http://localhost:8443/serviceValidate?service=http://localhost:3000&ticket=ST-xxx
```

## Custom Login Pages

Client systems can replace the default UAP login page by configuring `login-page-url` in:

```text
src/main/resources/application.yml
```

Example:

```yaml
uap:
  sso:
    clients:
      - id: custom-login-demo
        name: Custom Login Demo
        service-id: "^http://localhost:3000(/.*)?$"
        login-page-url: http://localhost:3000/login
        enabled: true
```

When a client redirects to:

```text
http://localhost:8443/login?service=http://localhost:3000
```

UAP redirects to the client's custom login page if configured. That page should call `POST /api/sso/login` with the same `service`.

## Test Accounts

Configured in `src/main/resources/application.yml`:

```text
admin / 123456
casuser / Mellon
```
