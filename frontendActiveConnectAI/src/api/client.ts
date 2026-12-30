import axios from 'axios';
import { tokenStorage } from '../features/auth/tokenStorage';
const PUBLIC_ROUTES = ['/login', '/register', '/send-verify-code'];
let refreshPromise: Promise<void> | null = null;
export const client = axios.create({
  baseURL: process.env.EXPO_PUBLIC_API_URL,
  timeout: 15000,
});
client.interceptors.request.use(async (config) => {
  const {accessToken} = await tokenStorage.get();
  if (accessToken) {
    config.headers.Authorization = `Bearer ${accessToken}`;
  }
  return config;
});
async function refreshAccessToken() {
  const {refreshToken} = await tokenStorage.get();
  if (!refreshToken) {
    throw new Error('No refresh token available');
  }
  const response = await axios.post<{accessToken: string}>(`${process.env.EXPO_PUBLIC_API_URL}/refresh`, {refreshToken},{timeout: 15000});
  const {accessToken} = response.data;
  await tokenStorage.saveAccessToken(accessToken);
}
client.interceptors.response.use(
  (response) => response,
  async (error) => {
    const originalRequest = error.config;
    if (error.response?.status === 401 && !originalRequest._retry &&
      !PUBLIC_ROUTES.includes(originalRequest.url)) {
        originalRequest._retry = true;
      if (!refreshPromise) {
        refreshPromise = refreshAccessToken().finally(() => {
          refreshPromise = null;
        });
      }
      try {
        await refreshPromise;
        return client(originalRequest);
      } catch (refreshError) {
         const status = axios.isAxiosError(refreshError)
    ? refreshError.response?.status
    : undefined;
  if (status === 400 || status === 401) {
    await tokenStorage.remove();
  }
  throw refreshError;
     }
    }
    throw error;
  
        }); 
          

