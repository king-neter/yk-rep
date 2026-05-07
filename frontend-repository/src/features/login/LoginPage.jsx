import React from 'react';

import { LoginForm } from '@/features/login/components/LoginForm.jsx';
import { LoginHeader } from '@/features/login/components/LoginHeader.jsx';
import { useLoginPage } from '@/features/login/hooks/useLoginPage.js';
import './login-page.css';

export default function LoginPage({ api, service }) {
  const login = useLoginPage({ api, service });

  return (
    <main className="login-shell">
      <section className="login-panel">
        <LoginHeader clientName={login.context?.clientName} />
        <LoginForm
          busy={login.busy}
          error={login.error}
          form={login.form}
          principal={login.principal}
          service={service}
          onFieldChange={login.updateField}
          onSubmit={login.submit}
        />
      </section>
    </main>
  );
}
