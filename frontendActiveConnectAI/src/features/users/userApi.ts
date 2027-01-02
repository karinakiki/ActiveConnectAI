import { client } from '@/api/client';
export type Profile = {
  name: string;
  lastname: string;
  email: string;
  bdate: string;
};
export type ChatUser = Omit<Profile, 'bdate'>;

// MOCK: backendul nu are inca o ruta pentru lista de utilizatori
const MOCK_USERS: ChatUser[] = [
  { name: 'Maria', lastname: 'Ionescu', email: 'cont.nou@example.com' },
  { name: 'Andrei', lastname: 'Pop', email: 'andrei.pop@example.com' },
  { name: 'Ioana', lastname: 'Muresan', email: 'ioana.muresan@example.com' },
];

export const userApi = {
    getProfile: async () => {
        const response = await client.get<Profile>('/api/profile');
        return response.data;
    },
    // Cand apare ruta, aici vine client.get
    getAll: async (): Promise<ChatUser[]> => {
        return MOCK_USERS;
    },
};