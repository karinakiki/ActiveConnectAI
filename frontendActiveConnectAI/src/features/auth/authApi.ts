import type { LoginInput } from './loginSchema';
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
   
};