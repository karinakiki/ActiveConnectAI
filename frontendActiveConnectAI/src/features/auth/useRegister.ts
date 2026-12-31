import { useMutation, useQueryClient } from '@tanstack/react-query';
import { authApi } from './authApi';
import type { RegisterInput } from './registerSchema';
import { tokenStorage } from './tokenStorage';
import { useRegisterStore } from './useregisterStore';
import { currentUserOptions } from '@/features/users/useCurrentUser';
import { useSessionStore } from '@/stores/sessionStore';
export const useRegister = () => {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: ({data,code}:{data:RegisterInput,code:string}) => authApi.register(data,code),
        onSuccess:async (tokens) =>{
            await tokenStorage.save(tokens);
            queryClient.resetQueries();
            await queryClient.prefetchQuery(currentUserOptions);
            // Datele de inregistrare contin parola, nu le pastram
            useRegisterStore.getState().clear();
            useSessionStore.getState().setLoggedIn(true);
        } ,
    });
}