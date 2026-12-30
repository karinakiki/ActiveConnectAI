import { zodResolver } from '@hookform/resolvers/zod';
import { Link } from 'expo-router';
import { Controller, useForm } from 'react-hook-form';
import { ScrollView, StyleSheet, Text, View } from 'react-native';
import { Button } from '@/components/Button';
import { DateField } from '@/components/DateField';
import { TextField } from '@/components/TextField';
import { registerSchema, type RegisterInput } from '@/features/auth/registerSchema';
import { colors, spacing, typography } from '@/theme';
import { useRegisterStore } from '@/features/auth/useregisterStore';
import { useSendCode } from '@/features/auth/useSendCode';
import{router} from 'expo-router';
const styles = StyleSheet.create({
  screen: {
    flex: 1,
    backgroundColor: colors.background,
  },
  content: {
    flexGrow: 1,
    gap: spacing.md,
    padding: spacing.lg,
  },
  title: {
    ...typography.title,
    color: colors.text,
  },
  row: {
    flexDirection: 'row',
    gap: spacing.md,
  },
  rowItem: {
    flex: 1,
  },
  link: {
    ...typography.label,
    color: colors.text,
    textAlign: 'center',
  },
  error: {
    ...typography.caption,
    color: colors.error,
  },
});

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
    <ScrollView
      style={styles.screen}
      contentContainerStyle={styles.content}
      keyboardShouldPersistTaps="handled"
    >
      <Text style={styles.title}>Creeaza cont</Text>

      <View style={styles.row}>
        <View style={styles.rowItem}>
          <Controller
            control={control}
            name="name"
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

        <View style={styles.rowItem}>
          <Controller
            control={control}
            name="forename"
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
        {error ? <Text style={styles.error}>A aparut o eroare la trimiterea codului de verificare. Te rugam sa incerci din nou.</Text> : null}
      <Button title="Continua" onPress={handleSubmit(onSubmit)} loading={isPending} />

      <Link href="/Login" style={styles.link}>
        Ai deja cont? Conecteaza-te
      </Link>
    </ScrollView>
  );
}
