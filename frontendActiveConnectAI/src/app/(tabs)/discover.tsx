import { StyleSheet, Text, View } from 'react-native';
import { Link } from 'expo-router';
import { colors, spacing, typography } from '@/theme';
import { useCurrentUser } from '@/features/users/useCurrentUser';


export default function DiscoverScreen() {
  const { data: currentUser } = useCurrentUser();

  return (
    <View style={styles.container}>
      <Text style={styles.title}>
        {currentUser ? `Salut, ${currentUser.name}!` : 'Salut!'}
      </Text>

      <Link href="/Login" style={styles.link}>
        Autentificare
      </Link>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: 'center',
    gap: spacing.lg,
    paddingHorizontal: spacing.lg,
    backgroundColor: colors.background,
  },
  title: {
    ...typography.title,
    color: colors.text,
  },
  link: {
    ...typography.label,
    color: colors.text,
    textAlign: 'center',
  },
});
