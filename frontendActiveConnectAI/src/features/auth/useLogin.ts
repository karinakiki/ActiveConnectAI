import{useMutation} from '@tanstack/react-query';
import{authApi} from './authApi';
import type { LoginInput } from './loginSchema';
import { tokenStorage } from './tokenStorage';

export const useLogin = () => {
    return useMutation({
        mutationFn: (data: LoginInput) => authApi.login(data),
        onSuccess: (tokens) => tokenStorage.save(tokens.accessToken, tokens.refreshToken),
    });
};
