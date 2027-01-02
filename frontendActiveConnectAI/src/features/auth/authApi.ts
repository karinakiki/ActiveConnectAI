import type { LoginInput } from './loginSchema';
import type { RegisterInput } from './registerSchema';
import { client } from '../../api/client';
export type AuthTokenKeys = {accessToken: string; refreshToken: string};
export const authApi = {    
    login: async (data: LoginInput) => {
        const {data: tokens}=await client.post<AuthTokenKeys>('/login', data);
        return tokens;
    },
    sendCode: async (email: string) => {
        await client.post('/send-verify-code', {email});

    },
    register: async ({confirmPassword, ...rest}: RegisterInput,code: string) => {
       const response= await client.post<AuthTokenKeys>('/register', {...rest, code});
            return response.data
    },
    logout: async (refreshToken: string) => {
        await client.post('/log-out', { refreshToken }, { timeout: 5000 });
    },
    logoutAll: async () => {
        await client.post('/api/logout-all', undefined, { timeout: 5000 });
    },
};