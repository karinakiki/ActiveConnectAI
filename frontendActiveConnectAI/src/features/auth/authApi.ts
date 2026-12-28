import type { LoginInput } from './loginSchema';
import { client } from '../../api/client';
export const authApi = {    
    login: async (data: LoginInput) => {
        const response=await client.post<string>('/login', data);
        return response.data;
    }
};