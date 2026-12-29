import { Pressable, Text, StyleSheet ,ActivityIndicator} from "react-native";
import { colors, radius, spacing, typography } from '../theme';

interface ButtonProps {
  title: string;
  onPress: () => void;
  disabled?: boolean;
  loading?: boolean;
}
const styles = StyleSheet.create({
  button: {
    backgroundColor: colors.primary,
    paddingHorizontal: spacing.lg,
    borderRadius: radius.md,
    height: 48,
    justifyContent: 'center',
  },
    pressed: {
    opacity: 0.75,
  },
  disabled: {
    backgroundColor: colors.border,
  },
  text: {
    ...typography.label,
    color: colors.text,
    textAlign: 'center',
  },
});
export const Button=({ title, onPress, disabled = false, loading = false }: ButtonProps) => {
  const isDisabled = disabled || loading;
  return (
    <Pressable
        onPress={onPress}
        disabled={isDisabled}
        style={({ pressed }) => [
          styles.button,
          pressed && styles.pressed,
          isDisabled && styles.disabled,
        ]}
      >
        {loading ? (
          <ActivityIndicator color={colors.text} />
        ) : (
          <Text style={styles.text}>{title}</Text>
        )}
      </Pressable>
  );
}