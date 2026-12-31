import { QueryClient, QueryClientProvider } from '@tanstack/react-query';
import { Stack } from 'expo-router';
import { useEffect } from 'react';
import { View } from 'react-native';
import { Brand } from '@/components/Brand';
import { tokenStorage } from '@/features/auth/tokenStorage';
import { useSessionStore } from '@/stores/sessionStore';
import { colors } from '@/theme';

const queryClient = new QueryClient();

export default function RootLayout() {
  const isLoggedIn = useSessionStore((state) => state.isLoggedIn);
  const setLoggedIn = useSessionStore((state) => state.setLoggedIn);

  useEffect(() => {
    tokenStorage
      .get()
      .then(({ refreshToken }) => {
        setLoggedIn(Boolean(refreshToken));
      })
      .catch(() => {
        setLoggedIn(false);
      });
  }, [setLoggedIn]);

  if (isLoggedIn === null) {
    return (
      <View style={{ flex: 1, alignItems: 'center', justifyContent: 'center', backgroundColor: colors.background }}>
        <Brand />
      </View>
    );
  }

  return (
    <QueryClientProvider client={queryClient}>
      <Stack>
        <Stack.Protected guard={isLoggedIn} redirectTo="Login">
          <Stack.Screen name="(tabs)" options={{ headerShown: false }} />
        </Stack.Protected>

        <Stack.Protected guard={!isLoggedIn} redirectTo="(tabs)">
          <Stack.Screen name="Login" options={{ headerShown: false }} />
          <Stack.Screen name="register" options={{ headerShown: false }} />
          <Stack.Screen
            name="verify-code"
            options={{
              title: 'Verificare email',
              headerShadowVisible: false,
              headerStyle: { backgroundColor: colors.background },
              headerTintColor: colors.text,
            }}
          />
        </Stack.Protected>
      </Stack>
    </QueryClientProvider>
  );
}
