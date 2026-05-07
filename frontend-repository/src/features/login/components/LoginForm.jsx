import React from 'react';

import { StatusMessage } from '@/shared/components/StatusMessage.jsx';
import { TextField } from '@/shared/components/TextField.jsx';

export function LoginForm({
  busy,
  error,
  form,
  principal,
  service,
  onFieldChange,
  onSubmit
}) {
  return (
    <form onSubmit={onSubmit} className="login-form">
      <TextField
        autoComplete="username"
        id="username"
        label="Account"
        value={form.username}
        onChange={(event) => onFieldChange('username', event.target.value)}
      />

      <TextField
        autoComplete="current-password"
        id="password"
        label="Password"
        type="password"
        value={form.password}
        onChange={(event) => onFieldChange('password', event.target.value)}
      />

      {service && <div className="service-line">{service}</div>}
      {error && <StatusMessage tone="error">{error}</StatusMessage>}
      {principal && <StatusMessage tone="success">Signed in as {principal.id}</StatusMessage>}

      <button className="primary-action" disabled={busy} type="submit">
        {busy ? 'Signing in' : 'Sign in'}
      </button>
    </form>
  );
}
