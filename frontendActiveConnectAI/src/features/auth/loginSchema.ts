import{z} from 'zod';

export const loginSchema = z.object({
  email: z.string().trim().toLowerCase().email({ message: 'Email invalid' }),
  password: z.string().min(1, { message: 'Parola este obligatorie' }),
});
export type LoginInput = z.infer<typeof loginSchema>;