import type { LoginInput } from './loginSchema';
import { client } from '../../api/client';
type AuthTokenKeys = {accessToken: string; refreshToken: string};
export const authApi = {    
    login: async (data: LoginInput) => {
        const {data: tokens}=await client.post<AuthTokenKeys>('/login', data);
        console.log('response', tokens.accessToken, tokens.refreshToken);
        return tokens;
    }
};