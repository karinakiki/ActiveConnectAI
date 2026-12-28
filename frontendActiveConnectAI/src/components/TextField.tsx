import {
  Pressable,
  StyleSheet,
  Text,
  TextInput,
  View,
  type TextInputProps,
} from 'react-native';
import { colors, radius, spacing, typography } from '@/theme';
import { useState } from 'react';
import { Ionicons } from '@expo/vector-icons';

interface TextFieldProps extends Omit<TextInputProps, 'style'> {
  label: string;
  value: string;
  onChangeText: (text: string) => void;
  error?: string;
}

const styles = StyleSheet.create({
  container: {
    gap: spacing.xs,
  },
  label: {
    ...typography.label,
    color: colors.text,
  },
  inputContainer: {
    position: 'relative',
  },
  input: {
    height: 48,
    paddingHorizontal: spacing.md,
    backgroundColor: colors.card,
    borderWidth: 1,
    borderColor: colors.border,
    borderRadius: radius.md,
    fontSize: typography.body.fontSize,
    color: colors.text,
  },
  inputWithIcon: {
    paddingRight: 48,
  },
  inputError: {
    borderColor: colors.error,
  },
  error: {
    ...typography.caption,
    color: colors.error,
  },
  eye: {
    position: 'absolute',
    right: 0,
    width: 48,
    height: 48,
    alignItems: 'center',
    justifyContent: 'center',
  },
});

export const TextField = ({
  label,
  error,
  secureTextEntry,
  ...inputProps
}: TextFieldProps) => {
  const [isHidden, setIsHidden] = useState(true);

  return (
    <View style={styles.container}>
      <Text style={styles.label}>{label}</Text>
      <View style={styles.inputContainer}>
        <TextInput
          {...inputProps}
          style={[
            styles.input,
            secureTextEntry && styles.inputWithIcon,
            error && styles.inputError,
          ]}
          placeholderTextColor={colors.textMuted}
          secureTextEntry={secureTextEntry && isHidden}
          accessibilityLabel={label}
        />
        {secureTextEntry ? (
          <Pressable
            style={styles.eye}
            onPress={() => setIsHidden((hidden) => !hidden)}
            accessibilityRole="button"
            accessibilityLabel={isHidden ? 'Arata parola' : 'Ascunde parola'}
          >
            <Ionicons
              name={isHidden ? 'eye-off' : 'eye'}
              size={24}
              color={colors.text}
            />
          </Pressable>
        ) : null}
      </View>
      {error ? <Text style={styles.error}>{error}</Text> : null}
    </View>
  );
};
