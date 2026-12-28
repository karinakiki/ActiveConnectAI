import * as SecureStore from 'expo-secure-store';

const TOKEN_KEY = 'auth_token';

export const tokenStorage = {
    save: async (token: string) => {
        await SecureStore.setItemAsync(TOKEN_KEY, token);
    },
    get: async () => {
        return await SecureStore.getItemAsync(TOKEN_KEY);
    },
    remove: async () => {
        await SecureStore.deleteItemAsync(TOKEN_KEY);
    }
}
