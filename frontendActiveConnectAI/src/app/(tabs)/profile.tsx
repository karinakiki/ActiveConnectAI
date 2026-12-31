import { StyleSheet, Text, View } from 'react-native';
import { Button } from '@/components/Button';
import { useLogout } from '@/features/auth/useLogout';
import { colors, spacing, typography } from '@/theme';

export default function ProfileScreen() {
  const { mutate: logout, isPending } = useLogout();

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Profil</Text>
      <Button title="Deconecteaza-te" onPress={() => logout()} loading={isPending} />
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
});
