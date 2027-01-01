import { useMutation, useQueryClient } from '@tanstack/react-query';
import { authApi } from './authApi';
import { tokenStorage } from './tokenStorage';
import { useSessionStore } from '@/stores/sessionStore';

export const useLogoutAll = () => {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: authApi.logoutAll,
        onSuccess: async () => {
            await tokenStorage.remove();
            useSessionStore.getState().setLoggedIn(false);
            queryClient.clear();
        },
    });
};
