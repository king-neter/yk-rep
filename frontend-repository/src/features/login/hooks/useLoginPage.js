import { useCallback, useEffect, useState } from 'react';

const DEFAULT_FORM = {
  username: 'casuser',
  password: 'Mellon'
};

export function useLoginPage({ api, service }) {
  const [context, setContext] = useState(null);
  const [form, setForm] = useState(DEFAULT_FORM);
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState('');
  const [principal, setPrincipal] = useState(null);

  const updateField = useCallback((name, value) => {
    setForm((current) => ({
      ...current,
      [name]: value
    }));
  }, []);

  useEffect(() => {
    let active = true;

    api.loadLoginContext(service)
      .then((body) => {
        if (active) {
          setContext(body);
        }
      })
      .catch(() => {
        if (active) {
          setContext(null);
        }
      });

    return () => {
      active = false;
    };
  }, [api, service]);

  useEffect(() => {
    if (!service) {
      return undefined;
    }

    let active = true;

    api.getCurrentPrincipal()
      .then(() => api.issueServiceTicket(service))
      .then((ticket) => {
        if (active && ticket?.redirectUrl) {
          window.location.assign(ticket.redirectUrl);
        }
      })
      .catch(() => {});

    return () => {
      active = false;
    };
  }, [api, service]);

  const submit = useCallback(async (event) => {
    event.preventDefault();
    setBusy(true);
    setError('');
    setPrincipal(null);

    try {
      const body = await api.login({
        ...form,
        service
      });

      if (body.redirectUrl) {
        window.location.assign(body.redirectUrl);
        return;
      }

      setPrincipal(body.principal);
    } catch (err) {
      setError(err.message || 'Login failed');
    } finally {
      setBusy(false);
    }
  }, [api, form, service]);

  return {
    busy,
    context,
    error,
    form,
    principal,
    submit,
    updateField
  };
}
