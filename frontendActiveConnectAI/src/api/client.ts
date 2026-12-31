import axios from 'axios';
import type { InternalAxiosRequestConfig } from 'axios';
import { tokenStorage } from '../features/auth/tokenStorage';
import { useSessionStore } from '../stores/sessionStore';

declare module 'axios' {
  interface InternalAxiosRequestConfig<D = any> {
    _retry?: boolean;
  }
}

const PUBLIC_ROUTES = ['/login', '/register', '/send-verify-code'];
let refreshPromise: Promise<void> | null = null;

export const client = axios.create({
  baseURL: process.env.EXPO_PUBLIC_API_URL,
  timeout: 15000,
});

client.interceptors.request.use(async (config) => {
  const { accessToken } = await tokenStorage.get();
  if (accessToken) {
    config.headers.Authorization = `Bearer ${accessToken}`;
  }
  return config;
});

async function refreshAccessToken(): Promise<void> {
  const { refreshToken } = await tokenStorage.get();
  if (!refreshToken) {
    await tokenStorage.remove();
    useSessionStore.getState().setLoggedIn(false);
    throw new Error('No refresh token available');
  }

  const response = await axios.post<{ accessToken: string }>(
    `${process.env.EXPO_PUBLIC_API_URL}/refresh`,
    { refreshToken },
    { timeout: 15000 },
  );
  await tokenStorage.saveAccessToken(response.data.accessToken);
}

client.interceptors.response.use(
  (response) => response,
  async (error: unknown) => {
    if (!axios.isAxiosError(error)) {
      throw error;
    }

    const originalRequest: InternalAxiosRequestConfig | undefined = error.config;
    if (
      !originalRequest ||
      error.response?.status !== 401 ||
      originalRequest._retry ||
      PUBLIC_ROUTES.includes(originalRequest.url ?? '')
    ) {
      throw error;
    }

    originalRequest._retry = true;
    if (!refreshPromise) {
      refreshPromise = refreshAccessToken().finally(() => {
        refreshPromise = null;
      });
    }

    try {
      await refreshPromise;
      return client(originalRequest);
    } catch (refreshError: unknown) {
      const status = axios.isAxiosError(refreshError)
        ? refreshError.response?.status
        : undefined;
      if (status === 400 || status === 401) {
        await tokenStorage.remove();
        useSessionStore.getState().setLoggedIn(false);
      }
      throw refreshError;
    }
  },
);
