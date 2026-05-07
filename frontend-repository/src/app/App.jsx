import React, { useMemo } from 'react';

import { createSsoApi } from '@/api/ssoApi.js';
import { getRuntimeConfig } from '@/config/runtime.js';
import LoginPage from '@/features/login/LoginPage.jsx';

export default function App() {
  const runtime = useMemo(() => getRuntimeConfig(), []);
  const ssoApi = useMemo(() => createSsoApi(runtime.issuer), [runtime.issuer]);

  return <LoginPage api={ssoApi} service={runtime.service} />;
}
