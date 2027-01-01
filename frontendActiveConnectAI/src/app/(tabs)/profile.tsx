import { Alert, StyleSheet, Text, View } from 'react-native';
import { Button } from '@/components/Button';
import { useLogout } from '@/features/auth/useLogout';
import { colors, spacing, typography } from '@/theme';
import { useLogoutAll } from '@/features/auth/useLogoutAll';

export default function ProfileScreen() {
  const { mutate: logout, isPending } = useLogout();
  const { mutate: logoutAll, isPending: isPendingAll, error } = useLogoutAll();

  const confirmLogoutAll = () => {
    Alert.alert(
      'Iesi de pe toate dispozitivele?',
      'Va trebui sa te conectezi din nou peste tot.',
      [
        { text: 'Anuleaza', style: 'cancel' },
        { text: 'Deconecteaza', style: 'destructive', onPress: () => logoutAll() },
      ],
    );
  };

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Profil</Text>
      <Button title="Deconecteaza-te" onPress={() => logout()} loading={isPending} />
      <Button title="Deconecteaza-te de pe toate dispozitivele" onPress={confirmLogoutAll} loading={isPendingAll} />
      {error ? (
        <Text style={styles.error}>Nu am putut face deconectarea. Incearca din nou.</Text>
      ) : null}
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
  error: {
    ...typography.caption,
    color: colors.error,
    textAlign: 'center',
  },
});
