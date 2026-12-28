import { Tabs } from 'expo-router';

export default function TabsLayout() {
  return (
    <Tabs
      screenOptions={{
        headerShown: false,
        tabBarActiveTintColor: '#67A90B',
        tabBarInactiveTintColor: '#778079',
      }}
    >
      <Tabs.Screen name="discover" options={{ title: 'Descoperă' }} />
      <Tabs.Screen name="groups" options={{ title: 'Grupuri' }} />
      <Tabs.Screen name="chat" options={{ title: 'Chat' }} />
      <Tabs.Screen name="profile" options={{ title: 'Profil' }} />
    </Tabs>
  );
}
