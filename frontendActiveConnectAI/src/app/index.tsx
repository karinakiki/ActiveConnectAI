import { Redirect } from 'expo-router';
import { useSessionStore } from '@/stores/sessionStore';

export default function Index() {
  const isLoggedIn = useSessionStore((state) => state.isLoggedIn);

  return <Redirect href={isLoggedIn ? '/discover' : '/Login'} />;
}
