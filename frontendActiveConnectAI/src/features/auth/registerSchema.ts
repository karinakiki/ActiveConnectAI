import { z } from 'zod';

const isInPast = (date: string) => new Date(date) < new Date();

export const registerSchema = z
  .object({
    name: z.string().trim().min(1, 'Prenumele este obligatoriu'),
    forename: z.string().trim().min(1, 'Numele este obligatoriu'),
    email: z.string().trim().toLowerCase().pipe(z.email('Email invalid')),
    password: z.string().min(8, 'Minimum 8 caractere'),
    confirmPassword: z.string().min(1, 'Confirma parola'),
    bdate: z.iso
      .date('Data invalida')
      .refine(isInPast, 'Data trebuie sa fie din trecut'),
  })
  .refine((data) => data.password === data.confirmPassword, {
    message: 'Parolele nu coincid',
    path: ['confirmPassword'],
  });

export type RegisterInput = z.infer<typeof registerSchema>;
