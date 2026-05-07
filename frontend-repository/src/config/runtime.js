import { normalizeBaseUrl } from '@/shared/utils/url.js';

const DEFAULT_API_BASE = 'http://localhost:8443';

export function getRuntimeConfig(location = window.location) {
  const query = new URLSearchParams(location.search);

  return {
    service: query.get('service') || '',
    issuer: normalizeBaseUrl(query.get('issuer') || import.meta.env.VITE_UAP_API_BASE || DEFAULT_API_BASE)
  };
}
