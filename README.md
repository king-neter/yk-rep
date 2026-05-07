# UAP

UAP is split into two independent project repositories:

```text
uap/
  backend-repository/
    uap-server/         Spring Boot SSO backend
  frontend-repository/  React + Vite login frontend
```

## Backend

The backend module uses the local Maven repository at:

```text
D:\Local_Repository
```

```powershell
cd backend-repository\uap-server
mvn clean package -DskipTests
tar -xf target\uap-server.tar.gz -C target
target\uap-server\bin\run.bat
```

IDEA main class:

```text
com.yqtek.uap.server.UapServerApplication
```

## Frontend

```powershell
cd frontend-repository
npm.cmd install
npm.cmd run dev
```

Default addresses:

```text
Backend:  http://localhost:8443
Frontend: http://localhost:5173/login
```
