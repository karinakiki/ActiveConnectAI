import{useMutation,useQueryClient} from '@tanstack/react-query';
import{authApi} from './authApi';
import type { LoginInput } from './loginSchema';
import { tokenStorage } from './tokenStorage';
import { currentUserOptions } from '@/features/users/useCurrentUser';
import { useSessionStore } from '@/stores/sessionStore';
export const useLogin = () => {
    const queryClient = useQueryClient();
    return useMutation({
        mutationFn: (data: LoginInput) => authApi.login(data),
        onSuccess:async (tokens) =>{
            await tokenStorage.save(tokens);
            queryClient.resetQueries();
            await queryClient.prefetchQuery(currentUserOptions);
            useSessionStore.getState().setLoggedIn(true);

        } ,
    });
};
