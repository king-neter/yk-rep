export class HttpError extends Error {
  constructor(message, options = {}) {
    super(message);
    this.name = 'HttpError';
    this.status = options.status;
    this.body = options.body;
  }
}

export async function requestJson(url, options = {}) {
  const headers = buildHeaders(options);
  const response = await fetch(url, {
    credentials: 'include',
    ...options,
    headers
  });
  const body = await readResponseBody(response);

  if (!response.ok) {
    throw new HttpError(body?.message || response.statusText || 'Request failed', {
      status: response.status,
      body
    });
  }

  return body;
}

function buildHeaders(options) {
  if (options.body === undefined || options.body === null) {
    return options.headers;
  }
  return {
    'Content-Type': 'application/json',
    ...options.headers
  };
}

async function readResponseBody(response) {
  const text = await response.text();
  if (!text) {
    return null;
  }

  try {
    return JSON.parse(text);
  } catch {
    return text;
  }
}
