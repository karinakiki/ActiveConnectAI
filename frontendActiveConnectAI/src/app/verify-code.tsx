import { isAxiosError } from 'axios';
import { useRouter } from 'expo-router';
import { useEffect, useState } from 'react';
import { Alert, StyleSheet, Text, TextInput, View } from 'react-native';
import { Controller, useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Button } from '@/components/Button';
import { useRegister } from '@/features/auth/useRegister';
import { useSendCode } from '@/features/auth/useSendCode';
import { useRegisterStore } from '@/features/auth/useregisterStore';
import { verifyCodeSchema, type VerifyCodeInput } from '@/features/auth/verifyCodeSchema';
import { colors, radius, spacing, typography } from '@/theme';

const styles = StyleSheet.create({
  screen: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: colors.background,
    padding: spacing.lg,
  },
  card: {
    width: '100%',
    maxWidth: 420,
    backgroundColor: colors.card,
    borderRadius: radius.lg,
    padding: spacing.lg,
    gap: spacing.md,
  },
  title: {
    ...typography.title,
    color: colors.text,
    textAlign: 'center',
  },
  description: {
    ...typography.body,
    color: colors.textMuted,
    textAlign: 'center',
  },
  email: {
    ...typography.label,
    color: colors.text,
    textAlign: 'center',
  },
  input: {
    width: '100%',
    height: 52,
    borderWidth: 1,
    borderColor: colors.border,
    borderRadius: radius.md,
    paddingHorizontal: spacing.md,
    textAlign: 'center',
    fontSize: 18,
    letterSpacing: 8,
    color: colors.text,
  },
  error: {
    ...typography.caption,
    color: colors.error,
    textAlign: 'center',
  },
});

function getRegisterErrorMessage(error: Error) {
  if (isAxiosError(error) && error.response?.status === 400) {
    return 'Cod gresit sau expirat';
  }

  if (isAxiosError(error) && error.response) {
    return 'A aparut o eroare. Incearca din nou.';
  }

  return 'Nu ne putem conecta la server';
}

function getResendErrorMessage(error: Error) {
  if (isAxiosError(error) && error.response) {
    return 'Codul nu a putut fi retrimis. Incearca din nou.';
  }

  return 'Nu ne putem conecta la server';
}

export default function VerifyCodeScreen() {
  const [secondsLeft, setSecondsLeft] = useState(60);
  const { control, handleSubmit, reset } = useForm<VerifyCodeInput>({
    resolver: zodResolver(verifyCodeSchema),
    defaultValues: {
        code: '',
    },
  });
  const registerStore = useRegisterStore();
  const { mutate: register, isPending, error } = useRegister();
  const {
    mutate: sendCode,
    isPending: isResending,
    error: resendError,
  } = useSendCode();
  const router = useRouter();
  const data = registerStore.data;
  const clearData = registerStore.clear;

  useEffect(() => {
    if (secondsLeft === 0) return;

    const timer = setTimeout(() => {
        setSecondsLeft((current) => current - 1);
    }, 1000);
    return () => clearTimeout(timer);
  }, [secondsLeft]);

  const handleResend = () => {
    if (!data) {
        router.replace('/register');
        return;
    }

    sendCode(data.email, {
        onSuccess: () => {
          reset({ code: '' });
          setSecondsLeft(60);
          Alert.alert('Cod retrimis', 'Am retrimis codul la adresa de email.');
        },
    });
  };

  const onSubmit = (input: VerifyCodeInput) => {
    if (!data) {
        router.replace('/register');
        return;
    }

    register({ data, code: input.code }, {
        onSuccess: () => {
          clearData();
          router.replace('/discover');
        },
    });
  };

  return (
    <View style={styles.screen}>
      <View style={styles.card}>
        <Text style={styles.title}>Verifica adresa de email</Text>
        <Text style={styles.description}>Introdu codul de verificare trimis la:</Text>
        {data?.email ? <Text style={styles.email}>{data.email}</Text> : null}
        <Controller
          control={control}
          name="code"
          render={({ field: { onChange, value }, fieldState }) => (
            <View style={{ gap: spacing.xs }}>
              <TextInput
                value={value}
                onChangeText={onChange}
                placeholder="------"
                keyboardType="numeric"
                maxLength={6}
                style={[
                  styles.input,
                  fieldState.error && { borderColor: colors.error },
                ]}
              />
              {fieldState.error ? (
                <Text style={styles.error}>{fieldState.error.message}</Text>
              ) : null}
            </View>
          )}
        />
        {error ? <Text style={styles.error}>{getRegisterErrorMessage(error)}</Text> : null}
        {resendError ? <Text style={styles.error}>{getResendErrorMessage(resendError)}</Text> : null}
        <Button title="Verifica codul" onPress={handleSubmit(onSubmit)} loading={isPending} />
        <Button
          title={secondsLeft > 0 ? `Retrimite codul (${secondsLeft}s)` : 'Retrimite codul'}
          onPress={handleResend}
          disabled={secondsLeft > 0}
          loading={isResending}
        />
      </View>
    </View>
  );
}