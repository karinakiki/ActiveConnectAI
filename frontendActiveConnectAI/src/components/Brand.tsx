import { Ionicons } from '@expo/vector-icons';
import { StyleSheet, Text, View } from 'react-native';
import { colors, radius, spacing, typography } from '@/theme';

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: spacing.sm,
  },
  logo: {
    width: 40,
    height: 40,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: colors.primary,
    borderRadius: radius.md,
  },
  name: {
    ...typography.title,
    color: colors.text,
  },
});

export const Brand = () => (
  <View style={styles.container}>
    <View style={styles.logo}>
      <Ionicons name="pulse" size={24} color={colors.text} />
    </View>
    <Text style={styles.name}>ActiveConnect</Text>
  </View>
);
