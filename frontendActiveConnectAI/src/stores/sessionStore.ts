import { create } from 'zustand';

type SessionStore = {
  isLoggedIn: boolean | null;
  setLoggedIn: (value: boolean) => void;
};

export const useSessionStore = create<SessionStore>((set) => ({
  isLoggedIn: null,
  setLoggedIn: (value) => set({ isLoggedIn: value }),
}));