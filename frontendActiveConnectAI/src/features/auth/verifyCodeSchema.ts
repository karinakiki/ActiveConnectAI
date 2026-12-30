import{z} from "zod";
export const verifyCodeSchema = z.object({
    code: z.string().regex(/^\d{6}$/, 'Codul are 6 cifre')
});
export type VerifyCodeInput = z.infer<typeof verifyCodeSchema>;

