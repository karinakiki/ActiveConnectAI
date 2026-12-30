import { useMutation } from '@tanstack/react-query';
import { authApi } from './authApi';
import type { RegisterInput } from './registerSchema';
import { tokenStorage } from './tokenStorage';
export const useRegister = () => {
    return useMutation({
        mutationFn: ({data,code}:{data:RegisterInput,code:string}) => authApi.register(data,code),
        onSuccess: (tokens) => tokenStorage.save(tokens),
    });
}