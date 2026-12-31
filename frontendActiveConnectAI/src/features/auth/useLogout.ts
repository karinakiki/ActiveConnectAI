import { useMutation, useQueryClient } from '@tanstack/react-query';
import { authApi } from './authApi';
import { tokenStorage } from './tokenStorage';
import { useSessionStore } from '@/stores/sessionStore';
export const useLogout = () => {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: async () => {
      const tokens = await tokenStorage.get();
      if (tokens.refreshToken) {
        await authApi.logout(tokens.refreshToken);
      }
    },
    onSettled: async () => {
      await tokenStorage.remove();
      // _layout inchide singur ecranele protejate si te duce la Login
      useSessionStore.getState().setLoggedIn(false);
      queryClient.clear();
    },
  });
};