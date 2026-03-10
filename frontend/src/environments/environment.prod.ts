export const environment = {
  production: true,
  // Empty string = relative path. In Docker, Nginx proxies /api/* → backend:8080
  // so Angular calls like `${apiUrl}/api/clientes` resolve correctly via the proxy.
  apiUrl: '',
};
