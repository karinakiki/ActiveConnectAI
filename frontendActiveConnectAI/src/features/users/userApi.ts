import { client } from '@/api/client';
export type Profile = {
  name: string;
  lastname: string;
  email: string;
  bdate: string;
};
export const userApi = {
    getProfile: async () => {
        const response = await client.get<Profile>('/api/profile');
        return response.data;
    }
};