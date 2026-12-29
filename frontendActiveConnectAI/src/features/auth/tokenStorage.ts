import * as SecureStore from 'expo-secure-store';

const TOKEN_KEY = 'auth_token';

export const tokenStorage = {
    save: async (authToken: string, refreshToken: string) => {
        await SecureStore.setItemAsync(TOKEN_KEY, authToken);
        await SecureStore.setItemAsync('refresh_token', refreshToken);
    },
    get: async () => {
        const accessToken = await SecureStore.getItemAsync(TOKEN_KEY);
        const refreshToken = await SecureStore.getItemAsync('refresh_token');
        return { accessToken, refreshToken };
    },
    remove: async () => {
        await SecureStore.deleteItemAsync(TOKEN_KEY);
        await SecureStore.deleteItemAsync('refresh_token');
    }
}
