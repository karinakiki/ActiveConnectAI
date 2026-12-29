import { useMutation } from '@tanstack/react-query';
import { authApi } from './authApi';

export const useSendCode = () =>
  useMutation({
    mutationFn: (email: string) => authApi.sendCode(email),
  });
