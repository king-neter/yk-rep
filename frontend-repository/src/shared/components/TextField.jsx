import React from 'react';

export function TextField({ id, label, ...inputProps }) {
  return (
    <label className="field" htmlFor={id}>
      <span>{label}</span>
      <input className="field__control" id={id} {...inputProps} />
    </label>
  );
}
