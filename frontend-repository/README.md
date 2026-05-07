# UAP SSO Login Frontend

## Project Layout

```text
src/
  api/                 HTTP client and SSO API wrappers
  app/                 Application bootstrap component
  config/              Runtime configuration from URL/env
  features/login/      Login page, page hooks and feature components
  shared/              Reusable components and utilities
  styles/              Global styles
```

```bash
npm install
npm run dev
```

On Windows, use `npm.cmd` if PowerShell cannot resolve npm correctly:

```powershell
npm.cmd install
npm.cmd run dev
```

Default backend:

```text
http://localhost:8443
```

Override it when needed:

```bash
set VITE_UAP_API_BASE=http://localhost:8443
npm run dev
```

If Vite reports `spawn EPERM`, Node is being blocked from starting child processes.
Check terminal permissions, antivirus rules, and whether the project is running from a
restricted IDE sandbox. Vite requires esbuild to start a local child process.
