import React from 'react';

export function StatusMessage({ children, tone }) {
  return <div className={`message message--${tone}`}>{children}</div>;
}
