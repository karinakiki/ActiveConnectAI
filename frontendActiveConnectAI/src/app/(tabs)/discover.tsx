import { StyleSheet, View } from 'react-native';
import { useSafeAreaInsets } from 'react-native-safe-area-context';
import { HeroCard } from '@/components/HeroCard';
import { useCurrentUser } from '@/features/users/useCurrentUser';
import { colors, spacing } from '@/theme';

export default function DiscoverScreen() {
  const insets = useSafeAreaInsets();
  const { data: currentUser } = useCurrentUser();

  return (
    <View style={[styles.container, { paddingTop: insets.top + spacing.md }]}>
      <HeroCard
        eyebrow={currentUser ? `SALUT, ${currentUser.name.toUpperCase()}` : 'SALUT'}
        title="Miscarea e mai faina impreuna."
        subtitle="Gaseste oameni cu care sa faci sport."
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    paddingHorizontal: spacing.lg,
    backgroundColor: colors.background,
  },
});
