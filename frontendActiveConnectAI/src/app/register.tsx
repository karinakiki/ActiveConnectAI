import { zodResolver } from '@hookform/resolvers/zod';
import { isAxiosError } from 'axios';
import { Link, router } from 'expo-router';
import { Controller, useForm } from 'react-hook-form';
import { StyleSheet, Text, View } from 'react-native';
import { AuthScreen } from '@/components/AuthScreen';
import { Button } from '@/components/Button';
import { DateField } from '@/components/DateField';
import { TextField } from '@/components/TextField';
import { registerSchema, type RegisterInput } from '@/features/auth/registerSchema';
import { colors, spacing, typography } from '@/theme';
import { useRegisterStore } from '@/features/auth/useregisterStore';
import { useSendCode } from '@/features/auth/useSendCode';

const styles = StyleSheet.create({
  row: {
    flexDirection: 'row',
    gap: spacing.md,
  },
  rowItem: {
    flex: 1,
  },
  link: {
    ...typography.label,
    fontWeight: 400,
    color: colors.textMuted,
    textAlign: 'center',
    paddingVertical: spacing.sm,
  },
  linkAction: {
    fontWeight: 700,
    color: colors.text,
  },
  error: {
    ...typography.caption,
    color: colors.error,
  },
});

function getSendCodeErrorMessage(error: Error) {
  const status = isAxiosError(error) ? error.response?.status : undefined;

  if (status === 401 || status === 409) {
    return 'Exista deja un cont cu acest email';
  }

  return 'Nu am putut trimite codul. Incearca din nou.';
}

export default function RegisterScreen() {
  const { control, handleSubmit } = useForm<RegisterInput>({
    resolver: zodResolver(registerSchema),
    defaultValues: {
      name: '',
      forename: '',
      email: '',
      bdate: '',
      password: '',
      confirmPassword: '',
    },
  });
  const registerStore = useRegisterStore();
  const { mutate: sendCode ,isPending,error} = useSendCode();

  const onSubmit = (data: RegisterInput) => {
    sendCode(data.email, {
      onSuccess: () => {
        registerStore.setData(data);
        router.push('/verify-code');
      },
    });
  };

  return (
    <AuthScreen
      eyebrow="CONT NOU"
      title="Hai in echipa."
      subtitle="Gaseste oameni cu care sa faci sport."
    >
      <View style={styles.row}>
        <View style={styles.rowItem}>
          <Controller
            control={control}
            name="name"
            render={({ field, fieldState }) => (
              <TextField
                label="Prenume"
                value={field.value}
                onChangeText={field.onChange}
                onBlur={field.onBlur}
                error={fieldState.error?.message}
              />
            )}
          />
        </View>

        <View style={styles.rowItem}>
          <Controller
            control={control}
            name="forename"
            render={({ field, fieldState }) => (
              <TextField
                label="Nume"
                value={field.value}
                onChangeText={field.onChange}
                onBlur={field.onBlur}
                error={fieldState.error?.message}
              />
            )}
          />
        </View>
      </View>

      <View style={styles.row}>
        <View style={styles.rowItem}>
          <Controller
            control={control}
            name="email"
            render={({ field, fieldState }) => (
              <TextField
                label="Email"
                value={field.value}
                onChangeText={field.onChange}
                onBlur={field.onBlur}
                keyboardType="email-address"
                autoCapitalize="none"
                error={fieldState.error?.message}
              />
            )}
          />
        </View>
      </View>

      <Controller
        control={control}
        name="bdate"
        render={({ field, fieldState }) => (
          <DateField
            label="Data nasterii"
            value={field.value}
            onChange={field.onChange}
            error={fieldState.error?.message}
          />
        )}
      />

      <Controller
        control={control}
        name="password"
        render={({ field, fieldState }) => (
          <TextField
            label="Parola"
            secureTextEntry
            value={field.value}
            onChangeText={field.onChange}
            onBlur={field.onBlur}
            autoCapitalize="none"
            error={fieldState.error?.message}
          />
        )}
      />

      <Controller
        control={control}
        name="confirmPassword"
        render={({ field, fieldState }) => (
          <TextField
            label="Confirma parola"
            secureTextEntry
            value={field.value}
            onChangeText={field.onChange}
            onBlur={field.onBlur}
            autoCapitalize="none"
            error={fieldState.error?.message}
          />
        )}
      />
      {error ? <Text style={styles.error}>{getSendCodeErrorMessage(error)}</Text> : null}
      <Button title="Continua" onPress={handleSubmit(onSubmit)} loading={isPending} />

      <Link href="/Login" style={styles.link}>
        Ai deja cont? <Text style={styles.linkAction}>Conecteaza-te</Text>
      </Link>
    </AuthScreen>
  );
}
