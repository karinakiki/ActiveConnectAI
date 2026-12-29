import { zodResolver } from '@hookform/resolvers/zod';
import { Link, useRouter } from 'expo-router';
import { Controller, useForm } from 'react-hook-form';
import { StyleSheet, Text, View } from 'react-native';
import { Button } from '@/components/Button';
import { TextField } from '@/components/TextField';
import { loginSchema, type LoginInput } from '@/features/auth/loginSchema';
import { colors, spacing, typography } from '@/theme';
import { useLogin } from '@/features/auth/useLogin';
import { isAxiosError } from 'axios';


const styles = StyleSheet.create({
  screen: {
    flex: 1,
    justifyContent: 'center',
    gap: spacing.lg,
    paddingHorizontal: spacing.lg,
    backgroundColor: colors.background,
  },
  title: {
    ...typography.title,
    color: colors.text,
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

function getLoginErrorMessage(error: Error) {
  if (isAxiosError(error) && error.response?.status === 400) {
    console.log("error to login");
    
     console.log('login error', error.code, error.response?.status, error.response?.data);
    return 'Email sau parola gresita';
  }
  
  return 'Nu ne putem conecta la server';
}

export default function LoginScreen() {
  const { control, handleSubmit } = useForm<LoginInput>({
    resolver: zodResolver(loginSchema),
    defaultValues: {
      email: '',
      password: '',
    },
  });

  const router = useRouter();
  const { mutate: login, isPending, error } = useLogin();

  const onSubmit = (data: LoginInput) => {
    login(data, {
      onSuccess: () => router.replace('/discover'),
    });
  };

  return (
    <View style={styles.screen}>
      <Text style={styles.title}>Login</Text>
      <Controller
        control={control}
        name="email"
        render={({ field, fieldState }) => (
          <TextField
            label="Email"
            placeholder="Enter your email"
            value={field.value}
            onChangeText={(text) => field.onChange(text)}
            onBlur={field.onBlur}
            keyboardType="email-address"
            autoCapitalize="none"
            error={fieldState.error?.message}
          />
        )}
      />
      <Controller
        control={control}
        name="password"
        render={({ field, fieldState }) => (
          <TextField
            label="Password"
            placeholder="Enter your password"
            secureTextEntry
            value={field.value}
            onChangeText={(text) => field.onChange(text)}
            onBlur={field.onBlur}
            keyboardType="default"
            autoCapitalize="none"
            error={fieldState.error?.message}
          />
        )}
      />
      {error ? <Text style={styles.error}>{getLoginErrorMessage(error)}</Text> : null}
      <Button
        title="Login"
        onPress={handleSubmit(onSubmit)}
        loading={isPending}
      />
      <Link href="/register" style={styles.link}>
        Don't have an account? Register here.
      </Link>
    </View>
  );
}