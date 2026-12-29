import { StyleSheet, View } from 'react-native';
import { Button } from '@/components/Button';
import { colors, spacing } from '@/theme';

export default function RegisterScreen() {
  return (
    <View style={styles.screen}>
      <Button title="Normal" onPress={() => console.log('apasat')} />
      <Button title="Dezactivat" onPress={() => console.log('apasat')} disabled />
      <Button title="Se incarca" onPress={() => console.log('apasat')} loading />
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