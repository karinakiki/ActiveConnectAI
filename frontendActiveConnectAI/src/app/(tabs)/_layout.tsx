import { Tabs } from 'expo-router';

// Tabul deschis dupa login; altfel Expo il alege pe primul alfabetic
export const unstable_settings = { anchor: 'discover' };

export default function TabsLayout() {
  return (
    <Tabs
      screenOptions={{
        headerShown: false,
        tabBarActiveTintColor: '#67A90B',
        tabBarInactiveTintColor: '#778079',
      }}
    >
      <Tabs.Screen name="discover" options={{ title: 'Descopera' }} />
      <Tabs.Screen name="groups" options={{ title: 'Grupuri' }} />
      <Tabs.Screen name="chat" options={{ title: 'Chat' }} />
      <Tabs.Screen name="profile" options={{ title: 'Profil' }} />
    </Tabs>
  );
}
