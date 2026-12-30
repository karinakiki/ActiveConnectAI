import { useMutation, useQueryClient } from '@tanstack/react-query';
import { router } from 'expo-router';
import { authApi } from './authApi';
import { tokenStorage } from './tokenStorage';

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
      queryClient.clear();
      //Pt butonul back 
      if (router.canDismiss()) router.dismissAll();
      
      router.replace('/Login');
    },
  });
};