import React from 'react';

export function LoginHeader({ clientName }) {
  return (
    <div className="brand-row">
      <div className="mark" aria-hidden="true">U</div>
      <div>
        <h1>UAP SSO</h1>
        <p>{clientName || 'Enterprise identity center'}</p>
      </div>
    </div>
  );
}
