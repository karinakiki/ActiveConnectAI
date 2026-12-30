import axios from 'axios';
import { tokenStorage } from '../features/auth/tokenStorage';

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