import { create } from 'zustand';
import type { RegisterInput } from './registerSchema';

interface RegisterStore {
  data: RegisterInput | null;
  setData: (data: RegisterInput) => void;
  clear: () => void;
}

export const useRegisterStore = create<RegisterStore>((set) => ({
  data: null,
  setData: (data) => set({ data }),
  clear: () => set({ data: null }),
}));