import { requestJson } from '@/api/httpClient.js';
import { toQueryString } from '@/shared/utils/url.js';

export function createSsoApi(apiBase) {
  return {
    loadLoginContext(service) {
      return requestJson(`${apiBase}/api/sso/context${toQueryString({ service })}`);
    },

    getCurrentPrincipal() {
      return requestJson(`${apiBase}/api/sso/me`);
    },

    issueServiceTicket(service) {
      return requestJson(`${apiBase}/api/sso/service-ticket`, {
        method: 'POST',
        body: JSON.stringify({ service })
      });
    },

    login(payload) {
      return requestJson(`${apiBase}/api/sso/login`, {
        method: 'POST',
        body: JSON.stringify(payload)
      });
    }
  };
}
