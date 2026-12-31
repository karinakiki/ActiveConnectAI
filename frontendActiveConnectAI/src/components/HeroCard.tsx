import { StyleSheet, Text, View } from 'react-native';
import { colors, radius, spacing, typography } from '@/theme';

interface HeroCardProps {
  title: string;
  eyebrow?: string;
  subtitle?: string;
}

const styles = StyleSheet.create({
  card: {
    gap: spacing.sm,
    padding: spacing.lg,
    backgroundColor: colors.primaryCard,
    borderRadius: radius.lg,
  },
  eyebrow: {
    ...typography.caption,
    fontWeight: 700,
    letterSpacing: 0.5,
    color: colors.primary,
  },
  title: {
    ...typography.hero,
    color: colors.textOnDark,
  },
  subtitle: {
    ...typography.label,
    fontWeight: 400,
    color: colors.textOnDark,
    opacity: 0.8,
  },
});

export const HeroCard = ({ title, eyebrow, subtitle }: HeroCardProps) => (
  <View style={styles.card}>
    {eyebrow ? <Text style={styles.eyebrow}>{eyebrow}</Text> : null}
    <Text style={styles.title} accessibilityRole="header">
      {title}
    </Text>
    {subtitle ? <Text style={styles.subtitle}>{subtitle}</Text> : null}
  </View>
);
