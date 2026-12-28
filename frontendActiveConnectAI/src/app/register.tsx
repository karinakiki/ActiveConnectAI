import { StyleSheet, View } from 'react-native';
import { Button } from '@/components/Button';
import { colors, spacing } from '@/theme';

export default function RegisterScreen() {
  return (
    <View style={styles.screen}>
      <Button title="Normal" onPress={() => console.log('apăsat')} />
      <Button title="Dezactivat" onPress={() => console.log('apăsat')} disabled />
      <Button title="Se încarcă" onPress={() => console.log('apăsat')} loading />
    </View>
  );
}

const styles = StyleSheet.create({
  screen: {
    flex: 1,
    padding: spacing.md,
    gap: spacing.md,
    backgroundColor: colors.background,
  },
});