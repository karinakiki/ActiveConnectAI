import { DateTimePickerAndroid } from '@react-native-community/datetimepicker';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import { colors, radius, spacing, typography } from '@/theme';
import { formatDate, toIsoDate } from '@/utils/date';

interface DateFieldProps {
  label: string;
  value: string;
  onChange: (date: string) => void;
  error?: string;
}

const DEFAULT_DATE = new Date(2000, 0, 1);

const styles = StyleSheet.create({
  container: {
    gap: spacing.xs,
  },
  label: {
    ...typography.label,
    color: colors.text,
  },
  input: {
    height: 48,
    justifyContent: 'center',
    paddingHorizontal: spacing.md,
    backgroundColor: colors.card,
    borderWidth: 1,
    borderColor: colors.border,
    borderRadius: radius.md,
  },
  inputError: {
    borderColor: colors.error,
  },
  pressed: {
    opacity: 0.75,
  },
  value: {
    fontSize: typography.body.fontSize,
    color: colors.text,
  },
  placeholder: {
    fontSize: typography.body.fontSize,
    color: colors.textMuted,
  },
  error: {
    ...typography.caption,
    color: colors.error,
  },
});

export const DateField = ({ label, value, onChange, error }: DateFieldProps) => {
  const displayValue = value ? formatDate(value) : 'Alege data';

  const openPicker = () => {
    DateTimePickerAndroid.open({
      mode: 'date',
      value: value ? new Date(`${value}T00:00:00`) : DEFAULT_DATE,
      maximumDate: new Date(),
      onValueChange: (_event, date) => onChange(toIsoDate(date)),
    });
  };

  return (
    <View style={styles.container}>
      <Text style={styles.label}>{label}</Text>
      <Pressable
        onPress={openPicker}
        style={({ pressed }) => [
          styles.input,
          error && styles.inputError,
          pressed && styles.pressed,
        ]}
        accessibilityRole="button"
        accessibilityLabel={`${label}, ${displayValue}`}
      >
        <Text style={value ? styles.value : styles.placeholder}>
          {displayValue}
        </Text>
      </Pressable>
      {error ? <Text style={styles.error}>{error}</Text> : null}
    </View>
  );
};
