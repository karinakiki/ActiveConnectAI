import { Link } from 'expo-router';
import { ActivityIndicator, FlatList, Pressable, StyleSheet, Text, View } from 'react-native';
import { useSafeAreaInsets } from 'react-native-safe-area-context';
import { useUsers } from '@/features/users/useUsers';
import { colors, radius, spacing, typography } from '@/theme';

export default function ChatScreen() {
  const { top } = useSafeAreaInsets();

  return (
    <View style={[styles.container, { paddingTop: top + spacing.md }]}>
      <Text style={styles.title}>Chat</Text>
      <FlatList
        data={useUsers().data}
        contentContainerStyle={styles.list}
        keyExtractor={(item) => item.email}
        renderItem={({ item }) => (
          <Link href={`/chat/${item.email}`} asChild>
            <Pressable style={styles.userItem}>
              <Text style={styles.userName}>{`${item.name} ${item.lastname}`}</Text>
            </Pressable>
          </Link>
        )}
        ListEmptyComponent={() => (
          <View style={styles.emptyContainer}>
            <ActivityIndicator size="large" color={colors.primary} />
            <Text style={styles.emptyText}>Loading users...</Text>
          </View>
        )}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    gap: spacing.md,
    paddingHorizontal: spacing.lg,
    backgroundColor: colors.background,
  },
  title: {
    ...typography.title,
    color: colors.text,
  },
  list: {
    gap: spacing.sm,
    paddingBottom: spacing.lg,
  },
  userItem: {
    padding: spacing.md,
    backgroundColor: colors.card,
    borderWidth: 1,
    borderColor: colors.border,
    borderRadius: radius.lg,
  },
  userName: {
    ...typography.body,
    fontWeight: 600,
    color: colors.text,
  },
  emptyContainer: {
    alignItems: 'center',
    gap: spacing.md,
    paddingVertical: spacing.xl,
  },
  emptyText: {
    ...typography.body,
    color: colors.textMuted,
    textAlign: 'center',
  },
});
